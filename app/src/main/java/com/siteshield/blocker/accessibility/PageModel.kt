package com.siteshield.blocker.accessibility

import ai.onnxruntime.OnnxTensor
import ai.onnxruntime.OrtEnvironment
import ai.onnxruntime.OrtSession
import java.io.Closeable
import java.io.DataInputStream
import java.io.InputStream
import java.nio.LongBuffer
import java.text.Normalizer
import kotlin.math.exp
import kotlin.math.sqrt

/** English WordPiece preprocessing and mean pooling, matched to ml/train.py. */
internal class PageModel(open: (String) -> InputStream) : Closeable {
    private val classes = listOf("Allow", "Adult", "Gambling", "Gaming", "Shopping", "Social", "Video", "Short Video")
    private val vocab = open("vocab.txt").bufferedReader().useLines { lines ->
        lines.withIndex().associate { it.value to it.index.toLong() }
    }
    private val words = Regex("[a-z0-9]+")
    private val accents = Regex("\\p{Mn}")
    private val env = OrtEnvironment.getEnvironment()
    private val hidden: Array<FloatArray>
    private val bias: FloatArray
    private val output: Array<FloatArray>
    private val intercept: FloatArray
    private val session: OrtSession

    init {
        DataInputStream(open("classifier.bin").buffered()).use { input ->
            require(input.readInt() == 0x53534e31)
            fun read(n: Int) = FloatArray(n) { input.readFloat() }
            hidden = Array(96) { read(384) }
            bias = read(96)
            output = Array(classes.size) { read(96) }
            intercept = read(classes.size)
            require(input.read() == -1)
        }
        session = OrtSession.SessionOptions().use { options ->
            options.setIntraOpNumThreads(2)
            options.setInterOpNumThreads(1)
            options.setCPUArenaAllocator(false)
            env.createSession(open("encoder.onnx").use { it.readBytes() }, options)
        }
    }

    internal fun tokens(text: String): LongArray {
        val normalized = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD).replace(accents, "")
        val ids = ArrayList<Long>(96)
        ids.add(101)
        for (match in words.findAll(normalized)) {
            val word = match.value
            val start = ids.size
            var pos = 0
            while (pos < word.length) {
                var end = minOf(word.length, pos + 64)
                var id: Long? = null
                while (end > pos) {
                    id = vocab[(if (pos == 0) "" else "##") + word.substring(pos, end)]
                    if (id != null) break
                    end--
                }
                if (id == null) {
                    ids.subList(start, ids.size).clear()
                    ids.add(100)
                    break
                }
                ids.add(id)
                pos = end
            }
            if (ids.size >= 95) break
        }
        return (ids.take(95) + 102L).toLongArray()
    }

    private fun embedding(text: String): FloatArray {
        val ids = tokens(text)
        val shape = longArrayOf(1, ids.size.toLong())
        fun tensor(data: LongArray) = OnnxTensor.createTensor(env, LongBuffer.wrap(data), shape)
        val pooled = FloatArray(384)
        tensor(ids).use { input ->
            tensor(LongArray(ids.size) { 1L }).use { mask ->
                tensor(LongArray(ids.size)).use { types ->
                    session.run(mapOf("input_ids" to input, "attention_mask" to mask, "token_type_ids" to types)).use {
                        val floats = (it[0] as OnnxTensor).floatBuffer
                        require(floats.remaining() == ids.size * pooled.size)
                        repeat(ids.size) { for (j in pooled.indices) pooled[j] += floats.get() }
                    }
                }
            }
        }
        val norm = sqrt(pooled.sumOf { (it * it).toDouble() }).toFloat()
        require(norm.isFinite() && norm > 0f)
        return FloatArray(384) { pooled[it] / norm }
    }

    private fun dot(x: FloatArray, w: FloatArray): Float {
        var value = 0f
        for (i in x.indices) value += x[i] * w[i]
        return value
    }

    // A score is a decision threshold, not a measured probability of correctness.
    fun score(text: String, expected: String): Double {
        val input = embedding(text)
        val features = FloatArray(96) { (dot(input, hidden[it]) + bias[it]).coerceAtLeast(0f) }
        val logits = FloatArray(classes.size) { dot(features, output[it]) + intercept[it] }
        val max = logits.max()
        val sums = logits.map { exp((it - max).toDouble()) }
        return sums[classes.indexOf(expected)] / sums.sum()
    }

    override fun close() = session.close()
}
