"""Train the SiteShield head. Input is a local zip, no page content is shipped."""
import hashlib, json, re, struct, sys, unicodedata, random
from pathlib import Path
from urllib.parse import urlsplit
import numpy as np
import onnxruntime as ort
import pandas as pd
from sklearn.model_selection import GroupShuffleSplit
from sklearn.neural_network import MLPClassifier
from sklearn.metrics import classification_report, confusion_matrix

assets = Path(__file__).resolve().parents[1] / "app/src/main/assets/page_ai"
source = Path(sys.argv[1])
assert hashlib.sha256(source.read_bytes()).hexdigest() == "68b5995c349cd45cce32240c8ac7ba60f8cb68f0e30384cd1ee341f9216bde13"
vocab = {t:i for i,t in enumerate((assets/"vocab.txt").read_text().splitlines())}
options = ort.SessionOptions()
options.intra_op_num_threads = 3
encoder = ort.InferenceSession(str(assets/"encoder.onnx"), options, providers=["CPUExecutionProvider"])
classes = ["Allow","Adult","Gambling","Gaming","Shopping","Social","Video","Short Video"]
rng = random.Random(631)
def encode(text):
    text = unicodedata.normalize("NFD", text.lower())
    text = "".join(c for c in text if unicodedata.category(c) != "Mn")
    ids = [101]
    for word in re.findall("[a-z0-9]+", text):
        pieces = []
        while word:
            for j in range(min(64,len(word)),0,-1):
                token = ("" if not pieces else "##") + word[:j]
                if token in vocab:
                    pieces.append(vocab[token])
                    word = word[j:]
                    break
            else:
                pieces = [100]
                break
        ids.extend(pieces)
        if len(ids) >= 95: break
    return ids[:95]+[102]

def embed(texts):
    key = hashlib.sha256(json.dumps(texts).encode() + (assets/"encoder.onnx").read_bytes()).hexdigest()
    cache = source.parent / (key+".npy")
    if cache.exists(): return np.load(cache)
    result = []
    for i in range(0,len(texts),16):
        seqs = [encode(t) for t in texts[i:i+16]]
        ids = np.zeros((len(seqs),max(map(len,seqs))),np.int64)
        for row,seq in enumerate(seqs): ids[row,:len(seq)] = seq
        mask = (ids != 0).astype(np.int64)
        h = encoder.run(None,dict(input_ids=ids,attention_mask=mask,token_type_ids=np.zeros_like(ids)))[0]
        v = (h*mask[:,:,None]).sum(1)
        result.extend(v / np.linalg.norm(v,axis=1,keepdims=True))
    np.save(cache,result)
    return np.array(result)

def group(url):
    host = urlsplit(url if "://" in url else "https://"+url).hostname or ""
    parts = host.split(".")
    return ".".join(parts[-3:] if len(parts[-1])==2 and len(parts)>2 and len(parts[-2])<=3 else parts[-2:])

labels = {"Adult":"Adult","Games":"Gaming","E-Commerce":"Shopping","Social Networking and Messaging":"Social","Streaming Services":"Video"}
df = pd.read_csv(source).drop_duplicates("cleaned_website_text").copy()
df["text"] = df.cleaned_website_text.str.split().str[:68].str.join(" ")
df = df[df.text.str.len() >= 80].drop_duplicates("text").reset_index(drop=True)
df["group"] = df.website_url.apply(group)
df["label"] = df.Category.map(labels).fillna("Allow").apply(classes.index)
train, test = next(GroupShuffleSplit(n_splits=1,test_size=.25,random_state=631).split(df,groups=df.group))
assert not set(df.group.iloc[train]) & set(df.group.iloc[test])
print("Embedding",len(df),"unique extracts",flush=True)
X = embed(df.text.tolist())
y = df.label.to_numpy()
print("Training rows",len(train),"evaluation rows",len(test),flush=True)
# Title, descriptive controls, call to action. Variations approximate short UI samples.
templates = {
"Adult": ("adult video streaming|adult movies online|porn videos|live sex cams|adult videos|xxx videos|porn movies|explicit adult films|adult cam network|uncensored adult cinema",
          "adult channels|porn categories|live sex shows|xxx movies|hd porn|porn stars|adult live streams|explicit video clips",
          "watch porn|watch full adult movie|play xxx video|start private show|join private show|watch adult videos"),
"Gambling": ("live casino|real money poker|sports betting|online sportsbook|online casino|casino games online|place football bets|bet on sports|virtual betting lounge|real money slots|play roulette for cash|sports wagering",
             "blackjack tables|live roulette|bet slip|live odds|free spins|deposit bonus|slot games|horse racing odds|poker tables|bonus spins",
             "deposit now|bet now|place bet|place your bets|claim bonus|play for real money|place wager"),
"Gaming": ("free online games|arcade games|play online games|browser games|free arcade games|multiplayer gaming|play action games|games arcade|instant browser gaming",
           "multiplayer games|arcade games|racing games|puzzle games|two player games|adventure games|action games",
           "play now|join game|start game|play game"),
"Shopping": ("online store|shop online|shopping cart|online shopping|apparel store|outlet shopping|clothing boutique|fashion marketplace|retail shop|new arrivals sale",
             "in stock|free shipping|product details|delivery options|select size|sale price|shipping options|customer ratings",
             "buy now|add to cart|proceed to checkout|add to bag"),
"Social": ("social network|community feed|social feed|friends timeline|community timeline|social networking|connect with friends|friend activity",
           "friend requests|people you may know|suggested friends|mutual friends|people to follow|suggested connections",
           "create post|share post|add friend|send friend request"),
"Video": ("watch movies|stream movies|watch series online|tv shows online|streaming cinema|movies on demand|watch films online|stream tv shows",
          "popular movies|trending shows|full episodes|more like this|new episodes|featured movies|top tv series",
          "watch now|play episode|start watching|play movie"),
"Short Video": ("short videos|trending reels|viral shorts|short video feed|discover reels|short clips|vertical video feed|video shorts",
                "original sound|more reels|trending sounds|popular sounds|viral audio|featured reels",
                "use this sound|next reel|next short|remix this reel")
}
safe = ("public service announcement|analysis of industry trends|mental wellbeing resources|staying safe online|a lesson for students|consumer complaints|parent advice|local newspaper|public policy hearing|understanding the dangers of|help with compulsive behaviour|financial advice|counseling services|critical analysis|university research|teacher resources|community clinic|prevention tips|support for families|behind the headlines|documentary about|how to stop|technical documentation|statistics course|risks of|schools and libraries|policy changes|public health campaign|responsible use|protect your children|report a scam|medical information|avoid scams|payment dispute|exposing fraud|breaking news").split("|")
samples = {}
for category, groups in templates.items():
    titles,details,actions = (g.split("|") for g in groups)
    for title in titles:
        samples[title] = classes.index(category)
    for i in range(300):
        title,action = rng.choice(titles),rng.choice(actions)
        terms = rng.sample(details,rng.choice([1,1,2,3]))
        page = " ".join([title]+terms+[action])
        samples[page] = classes.index(category)
        if i%2 == 0:
            cue = rng.choice(safe)
            samples[(cue+" "+page) if i%4 else (page+" "+cue)] = 0
print("Embedding",len(samples),"synthetic snippets",flush=True)
extra = embed(list(samples))
model = MLPClassifier(hidden_layer_sizes=(96,), activation="relu", alpha=.06, max_iter=160,
                      batch_size=64, random_state=631, learning_rate_init=.003)
model.fit(np.vstack([X[train],extra]), np.r_[y[train],list(samples.values())])
weights = assets/"classifier.bin"
with weights.open("wb") as f:
    f.write(b"SSN1")
    for w,b in zip(model.coefs_,model.intercepts_):
        f.write(w.T.astype(">f4").tobytes())
        f.write(b.astype(">f4").tobytes())
probs = model.predict_proba(X[test])
pred = probs.argmax(1)
print(classification_report(y[test],pred,labels=range(8),target_names=classes,zero_division=0))
report = dict(dataset_sha256=hashlib.sha256(source.read_bytes()).hexdigest(),
    classes=classes,train_web=len(train),train_synthetic=len(samples),held_out_web=len(test),
    held_out_groups=int(df.group.iloc[test].nunique()),raw_accuracy=float(np.mean(pred==y[test])),
    raw_confusion_matrix=confusion_matrix(y[test],pred,labels=range(8)).tolist(),
    raw_scores_above_090=int(((pred!=0)&(probs.max(1)>=.90)).sum()),
    false_positives_above_090=int(((y[test]==0)&(pred!=0)&(probs.max(1)>=.90)).sum()),
    head_sha256=hashlib.sha256(weights.read_bytes()).hexdigest())
print(report)
Path(__file__).with_name("evaluation.json").write_text(json.dumps(report,indent=2)+"\n")
