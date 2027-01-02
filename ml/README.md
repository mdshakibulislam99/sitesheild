# SiteShield offline classifier 1.2.0

A frozen, quantized [MiniLM-L6-v2 encoder](https://huggingface.co/sentence-transformers/all-MiniLM-L6-v2/tree/1110a243fdf4706b3f48f1d95db1a4f5529b4d41) produces a normalized 384-dimensional mean-pooled vector. SiteShield trains a 96-unit ReLU layer and an eight-way softmax output on those embeddings. The transformer weights are unchanged. ONNX Runtime executes the encoder locally. Kotlin runs the trained head. The app has no network permission.

## Training

Use Python 3.9 with numpy 2.0.2, pandas 2.3.3, scikit-learn 1.6.1 and onnxruntime 1.19.2. Download the [Website Classification dataset](https://www.kaggle.com/datasets/hetulmehta/website-classification) as web.zip. The program verifies the input checksum. It caches embeddings beside the zip. Keep that directory outside the app. From the repository root, run:

    python3 ml/train.py /path/to/web.zip
    ./gradlew :app:testDebugUnitTest

The bundled encoder is onnx/model_qint8_arm64.onnx, SHA-256 4278337fd0ff3c68bfb6291042cad8ab363e1d9fbc43dcb499fe91c871902474. The original vocab.txt Git blob is fb140275c155a9c7c5a3b3e0e77a9e839594a938. The tokenizer uses lowercased, accent-stripped ASCII letters and digits and at most 96 WordPiece tokens. Keep preprocessing, class order and layer dimensions in sync with PageModel.kt. Training writes classifier.bin and evaluation.json. Variations in floating-point libraries can change the exact output.

## Evaluation

1,408 source records yielded 1,356 usable, deduplicated leading extracts. The split uses approximate domain groups and a fixed seed. 1,025 web extracts and 2,986 synthetic snippets train the head. The evaluation set contains 331 other extracts across 323 groups. We map education, health, business, travel, sports, news, photography, computers, food, law/government and forums to Allow. The other mappings are in train.py.

The raw model picked the right class on 314/331 extracts. Three of 242 Allow examples received a restricted label as the top choice. Requiring a restricted score of at least 0.90 gave 32 restricted predictions on 89 restricted examples and zero on 242 Allow examples. This is a conservative operating point, not a calibrated probability. The app requires additional structural and safety checks, so these counts are not estimates of installed blocking performance.

This dataset contains only two Adult examples in the test partition and no explicit Gambling or Short Video classes. Those two classes use synthetic training data. The examples are cleaned website text, not Android accessibility trees. A broader independent browser evaluation is needed, especially for mixed content, other languages, new sites, and sensitive contexts. Never treat a model decision as proof a site is safe or unsafe.
