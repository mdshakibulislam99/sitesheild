package com.siteshield.blocker.data

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.sqlite.db.SupportSQLiteOpenHelper
import java.io.File
import java.security.KeyStore
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import net.zetetic.database.sqlcipher.SQLiteDatabase
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory

internal object EncryptedDatabase : SupportSQLiteOpenHelper.Factory {
    private const val ALIAS = "siteshield.room.v1"
    private const val STORE = "AndroidKeyStore"
    private const val TRANSFORM = "AES/GCM/NoPadding"

    override fun create(configuration: SupportSQLiteOpenHelper.Configuration): SupportSQLiteOpenHelper {
        System.loadLibrary("sqlcipher")
        val context = configuration.context
        val file = context.getDatabasePath(requireNotNull(configuration.name))
        val plain = file.exists() && file.length() >= 16 && file.inputStream().use {
            val header = ByteArray(16)
            it.read(header) == 16 && header.contentEquals("SQLite format 3\u0000".toByteArray())
        }
        val password = password(context, plain || file.length() == 0L)
        if (plain) migrate(file, password)
        return SupportOpenHelperFactory(password).create(configuration)
    }

    // The background guards need database access without an interactive prompt.
    // Only a wrapped random passphrase is stored in app-private preferences.
    private fun password(context: Context, canCreate: Boolean): ByteArray {
        val prefs = context.getSharedPreferences("database_keys", Context.MODE_PRIVATE)
        val wrapped = prefs.getString(ALIAS, null)
        val store = KeyStore.getInstance(STORE).apply { load(null) }
        val existing = store.getKey(ALIAS, null) as? SecretKey
        val cipher = Cipher.getInstance(TRANSFORM)
        if (wrapped != null) {
            val bytes = Base64.decode(wrapped, Base64.NO_WRAP)
            cipher.init(Cipher.DECRYPT_MODE, checkNotNull(existing), GCMParameterSpec(128, bytes, 0, 12))
            return cipher.doFinal(bytes, 12, bytes.size - 12)
        }
        check(canCreate) { "Missing database key" }
        val key = existing ?: KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, STORE).run {
            init(KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256).build())
            generateKey()
        }
        val pass = Base64.encode(SecureRandom().generateSeed(32), Base64.NO_WRAP)
        cipher.init(Cipher.ENCRYPT_MODE, key)
        check(cipher.iv.size == 12)
        val sealed = cipher.iv + cipher.doFinal(pass)
        check(prefs.edit().putString(ALIAS, Base64.encodeToString(sealed, Base64.NO_WRAP)).commit())
        return pass
    }

    private fun open(file: File, password: ByteArray) =
        SQLiteDatabase.openDatabase(file.path, password, null, SQLiteDatabase.OPEN_READWRITE,
            { _, error -> throw error }, null)

    private fun SQLiteDatabase.scalar(sql: String) = rawQuery(sql, null).use {
        check(it.moveToFirst())
        it.getString(0)
    }

    // Run under AppDatabase's singleton lock before Room opens any connections.
    // Keep the original until the encrypted copy is independently reopened and checked.
    private fun migrate(file: File, password: ByteArray) {
        val temp = File(file.path + ".encrypting")
        android.database.sqlite.SQLiteDatabase.deleteDatabase(temp)
        check(temp.createNewFile())
        val version = open(file, byteArrayOf()).use { db ->
            check(db.scalar("PRAGMA journal_mode=DELETE").equals("delete", true))
            val version = db.version
            check(version == 3) { "Unsupported database version" }
            db.execSQL("ATTACH DATABASE ? AS secured KEY ?", arrayOf(temp.path, password.toString(Charsets.UTF_8)))
            db.rawQuery("SELECT sqlcipher_export('secured')", null).use { check(it.moveToFirst()) }
            db.execSQL("PRAGMA secured.user_version=$version")
            for (table in listOf("blocked_sites", "blocked_apps", "blocked_keywords", "schedule_rules", "dns_logs")) {
                check(db.scalar("SELECT count(*) FROM main.$table") == db.scalar("SELECT count(*) FROM secured.$table"))
            }
            db.execSQL("DETACH DATABASE secured")
            version
        }
        open(temp, password).use { db ->
            check(db.version == version && db.scalar("PRAGMA integrity_check") == "ok")
            check(db.scalar("PRAGMA journal_mode=DELETE").equals("delete", true))
        }
        android.system.Os.rename(temp.path, file.path)
    }
}
