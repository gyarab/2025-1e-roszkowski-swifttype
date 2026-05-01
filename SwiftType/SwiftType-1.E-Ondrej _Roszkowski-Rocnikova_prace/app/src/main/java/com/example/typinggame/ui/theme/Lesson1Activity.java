package com.example.typinggame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.ComponentActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Lesson1Activity extends ComponentActivity {

    private final List<String> words = Arrays.asList(
            "the", "and", "for", "are", "but", "not", "you", "all", "can", "her",
            "was", "one", "our", "out", "day", "get", "has", "him", "his", "how",
            "man", "new", "now", "old", "see", "two", "way", "who", "boy", "did",
            "its", "let", "put", "say", "she", "too", "use", "dad", "mom", "run",
            "eat", "big", "far", "few", "got", "had", "hot", "joy", "key", "lay",
            "leg", "lot", "low", "mad", "map", "may", "met", "mix", "mud", "net",
            "odd", "off", "oil", "own", "pay", "pet", "pie", "pig", "pin", "pop",
            "pot", "red", "rip", "rob", "row", "rub", "rug", "sad", "sat", "set",
            "sin", "sip", "sit", "six", "sky", "son", "spy", "sum", "sun", "tab",
            "tan", "tap", "tar", "tax", "tea", "ten", "tie", "tip", "toe", "top",
            "toy", "try", "tub", "tug", "van", "war", "web", "wet", "win", "wit",
            "won", "ace", "act", "add", "age", "ago", "aid", "aim", "air", "ant",
            "arc", "arm", "art", "ash", "ask", "axe", "bag", "ban", "bar", "bat",
            "bay", "bin", "bit", "bow", "box", "bud", "bug", "bun", "bus", "buy",
            "cab", "cap", "car", "cat", "cop", "cow", "cry", "cup", "cut", "dam",
            "den", "dew", "dig", "dim", "dip", "dog", "dot", "dry", "dug", "dye",
            "ear", "egg", "ego", "end", "fan", "fat", "fee", "fig", "fit", "fix",
            "fly", "fog", "fun", "fur", "gap", "gas", "gel", "gem", "god", "gut",
            "hat", "hay", "hen", "hip", "hit", "hop", "hub", "hug", "hum", "hut",
            "ice", "ill", "ink", "inn", "jab", "jam", "jar", "jaw", "jet", "job",
            "jog", "jot", "jug", "keg", "kit", "lab", "lad", "lap", "law", "lid",
            "lip", "lit", "log", "nap", "nod", "nab", "nag",
            "able", "acid", "aged", "also", "area", "army", "away", "baby", "back",
            "ball", "band", "bank", "base", "bath", "bear", "beat", "been", "bell",
            "best", "bill", "bird", "bite", "blow", "blue", "boat", "body", "bomb",
            "bond", "bone", "book", "boom", "boot", "born", "both", "burn", "busy",
            "call", "calm", "came", "card", "care", "case", "cash", "cast", "cave",
            "cell", "chat", "chip", "city", "clay", "coal", "coat", "code", "coin",
            "cold", "come", "cook", "cool", "cope", "copy", "core", "corn", "cost",
            "crew", "crop", "cure", "dark", "data", "date", "dawn", "dead", "deal",
            "dear", "debt", "deep", "deny", "desk", "diet", "dirt", "dish", "disk",
            "door", "dose", "down", "draw", "drip", "drop", "drug", "drum", "dull",
            "dump", "dusk", "dust", "duty", "each", "earn", "ease", "east", "easy",
            "edge", "even", "ever", "evil", "exam", "exit", "face", "fact", "fail",
            "fair", "fall", "fame", "farm", "fast", "fate", "feed", "feel", "feet",
            "fell", "felt", "file", "fill", "film", "find", "fine", "fire", "firm",
            "fish", "fist", "flag", "flat", "flew", "flip", "flow", "foam", "fold",
            "folk", "fond", "food", "fool", "ford", "fork", "form", "fort", "foul",
            "four", "free", "from", "fuel", "full", "fund", "gain", "game", "gang",
            "gate", "gave", "gear", "gene", "gift", "give", "glad", "glow", "goal",
            "goes", "gold", "golf", "gone", "good", "gown", "grab", "gray", "grew",
            "grey", "grid", "grip", "grow", "gulf", "gust", "hack", "hail", "hair",
            "half", "hall", "halt", "hand", "hang", "hard", "harm", "hate", "haul",
            "have", "head", "heal", "heap", "heat", "heel", "held", "hell", "help",
            "herd", "here", "hero", "hide", "high", "hike", "hill", "hint", "hire",
            "hold", "hole", "holy", "home", "hood", "hook", "hope", "horn", "hose",
            "host", "hour", "huge", "hung", "hunt", "hurt", "idea", "into", "iron",
            "item", "jack", "jail", "join", "joke", "jump", "just", "keen", "keep",
            "kill", "kind", "king", "knee", "knew", "know", "lack", "lake", "lamb",
            "lamp", "land", "lane", "last", "late", "lead", "leaf", "lean", "leap",
            "left", "lend", "lick", "life", "lift", "like", "lime", "line", "link",
            "lion", "list", "live", "load", "loan", "lock", "loft", "lone", "long",
            "look", "loop", "lord", "lose", "loss", "lost", "loud", "love", "luck",
            "lump", "lung", "made", "mail", "main", "make", "male", "mall", "mark",
            "mass", "mate", "math", "maze", "meal", "mean", "meet", "melt", "menu",
            "mild", "mile", "milk", "mill", "mind", "mine", "mint", "miss", "mist",
            "mode", "mood", "moon", "more", "most", "move", "much", "muse", "must",
            "myth", "nail", "name", "navy", "near", "neck", "need", "nest", "next",
            "nice", "nine", "none", "norm", "nose", "note", "numb", "open", "oven",
            "over", "pace", "pack", "page", "paid", "pain", "pale", "palm", "park",
            "part", "pass", "past", "path", "peak", "pick", "pile", "pill", "pine",
            "pink", "pipe", "plan", "play", "plot", "plug", "plus", "poem", "poet",
            "pole", "pond", "pool", "poor", "pork", "port", "post", "pour", "pray",
            "prey", "pull", "pump", "pure", "push", "race", "rage", "raid", "rail",
            "rain", "rank", "rare", "rate", "read", "real", "rear", "rely", "rent",
            "rest", "rice", "rich", "ride", "ring", "riot", "rise", "risk", "road",
            "roar", "rock", "role", "roll", "roof", "room", "root", "rope", "rose",
            "rule", "rush", "rust", "safe", "sail", "sake", "sale", "salt", "same",
            "sand", "save", "seal", "seam", "seat", "seed", "seek", "seem", "self",
            "sell", "send", "sent", "shin", "ship", "shoe", "shop", "shot", "show",
            "shut", "sick", "side", "sign", "silk", "sing", "sink", "site", "size",
            "skin", "slam", "slim", "slip", "slow", "snap", "snow", "soak", "soap",
            "sock", "soft", "soil", "sold", "sole", "some", "song", "sore", "sort",
            "soul", "soup", "sour", "spin", "spot", "stab", "star", "stay", "stem",
            "step", "stew", "stir", "stop", "such", "suit", "swan", "swap", "swim",
            "tail", "take", "tale", "talk", "tall", "tame", "tank", "tape", "task",
            "tear", "tell", "tend", "tent", "term", "test", "text", "than", "that",
            "them", "then", "they", "thin", "this", "tide", "tile", "till", "time",
            "tire", "toad", "told", "toll", "tone", "tool", "toss", "tour", "town",
            "trap", "tree", "trim", "trip", "true", "tube", "tune", "turn", "twin",
            "type", "upon", "used", "vain", "vary", "vast", "vein", "very", "view",
            "vine", "vote", "wade", "wage", "wake", "walk", "wall", "want", "ward",
            "warm", "wash", "wave", "weak", "weed", "week", "well", "went", "were",
            "west", "what", "when", "wide", "wife", "wild", "will", "wind", "wine",
            "wing", "wipe", "wire", "wise", "wish", "with", "wolf", "wood", "wool",
            "word", "work", "worm", "yard", "yarn", "year", "yell", "your", "zero",
            "zone", "about", "above", "abuse", "acute", "admit", "after", "again",
            "agent", "agree", "ahead", "alarm", "album", "alert", "alike", "alive",
            "allow", "alone", "along", "altar", "alter", "angel", "anger", "angle",
            "angry", "ankle", "apart", "apple", "apply", "arena", "argue", "arise",
            "armor", "array", "arrow", "aside", "asset", "attic", "audio", "avoid",
            "awake", "award", "aware", "awful", "badly", "baker", "basic", "basis",
            "beach", "beast", "began", "begin", "being", "below", "bench", "bible",
            "birth", "black", "blade", "blame", "blank", "blast", "blaze", "bleed",
            "blend", "bless", "blind", "block", "blood", "bloom", "board", "boost",
            "bound", "brain", "brave", "bread", "break", "breed", "brick", "bride",
            "brief", "bring", "broad", "broke", "brook", "broom", "brown", "brush",
            "buddy", "build", "built", "bully", "bunch", "burst", "buyer", "cabin",
            "carry", "cause", "chain", "chair", "chaos", "charm", "chase", "cheap",
            "check", "cheek", "cheer", "chess", "chest", "chief", "child", "chunk",
            "civic", "civil", "claim", "class", "clean", "clear", "clerk", "click",
            "cliff", "climb", "clock", "close", "cloth", "cloud", "clown", "coach",
            "coast", "comet", "comic", "coral", "count", "court", "cover", "crack",
            "craft", "crane", "crash", "crazy", "cream", "creek", "crime", "cross",
            "crowd", "crown", "cruel", "crush", "curve", "cycle", "daily", "dance",
            "death", "debut", "delay", "depth", "devil", "dirty", "dizzy", "dodge",
            "doubt", "draft", "drain", "drama", "drawn", "dream", "dress", "drift",
            "drill", "drink", "drive", "drove", "drown", "drunk", "dying", "eager",
            "early", "earth", "eight", "elite", "email", "empty", "enemy", "enjoy",
            "enter", "entry", "equal", "error", "essay", "event", "every", "exact",
            "exile", "exist", "extra", "fable", "faith", "false", "fancy", "fatal",
            "fault", "feast", "ferry", "fever", "field", "fifth", "fifty", "fight",
            "final", "first", "fixed", "flame", "flash", "flesh", "float", "flood",
            "floor", "flour", "fluid", "flute", "focus", "force", "forge", "forth",
            "forum", "found", "frame", "frank", "fraud", "fresh", "front", "frost",
            "fruit", "fully", "funny", "ghost", "giant", "given", "glass", "gloom",
            "glove", "going", "grace", "grade", "grain", "grand", "grant", "grape",
            "grasp", "grass", "grave", "great", "greed", "green", "greet", "grief",
            "grind", "groan", "gross", "group", "grove", "guard", "guess", "guest",
            "guide", "guilt", "gusto", "habit", "handy", "happy", "harsh", "haste",
            "haunt", "haven", "heart", "heavy", "hedge", "hence", "hinge", "honey",
            "honor", "horse", "hotel", "hound", "house", "human", "humor", "hurry",
            "ideal", "image", "imply", "index", "inner", "input", "issue", "jewel",
            "judge", "juice", "juicy", "keeps", "knack", "kneel", "knife", "knock",
            "known", "label", "large", "laser", "later", "laugh", "layer", "learn",
            "lease", "least", "leave", "legal", "lemon", "level", "light", "limit",
            "liver", "local", "lodge", "logic", "loose", "lower", "loyal", "lucky",
            "lunch", "lyric", "magic", "major", "maker", "maple", "march", "marry",
            "match", "mayor", "media", "mercy", "merit", "metal", "might", "minor",
            "minus", "model", "money", "month", "moral", "motor", "mount", "mouse",
            "mouth", "movie", "music", "nasty", "nerve", "never", "night", "noise",
            "north", "noted", "novel", "nurse", "occur", "ocean", "offer", "often",
            "olive", "opera", "orbit", "order", "other", "outer", "paint", "panic",
            "paper", "party", "pasta", "patch", "pause", "peace", "pearl", "penny",
            "phase", "phone", "photo", "piano", "piece", "pilot", "pinch", "pixel",
            "pizza", "place", "plain", "plane", "plant", "plate", "plaza", "point",
            "polar", "poppy", "porch", "pound", "power", "press", "price", "pride",
            "prime", "print", "prior", "prize", "probe", "proof", "prose", "proud",
            "prove", "pulse", "pupil", "puppy", "purse", "queen", "query", "quest",
            "quick", "quiet", "quota", "quote", "radar", "radio", "raise", "rally",
            "ranch", "range", "rapid", "ratio", "reach", "ready", "realm", "rebel",
            "refer", "reign", "relax", "rider", "ridge", "rifle", "right", "risky",
            "rival", "river", "robot", "rocky", "rogue", "rough", "round", "route",
            "royal", "rugby", "ruler", "rural", "saint", "salad", "sauce", "scale",
            "scare", "scene", "scent", "score", "scout", "screw", "seize", "sense",
            "serve", "seven", "shade", "shaft", "shake", "shall", "shame", "shape",
            "share", "shark", "sharp", "sheep", "sheet", "shelf", "shell", "shift",
            "shine", "shirt", "shock", "shore", "short", "shout", "shove", "siege",
            "sight", "silly", "since", "sixth", "sixty", "skill", "skull", "slave",
            "sleep", "slice", "slide", "slope", "smart", "smell", "smile", "smoke",
            "snake", "solar", "solid", "solve", "sorry", "south", "space", "spare",
            "spark", "speak", "spear", "speed", "spell", "spend", "spill", "spine",
            "spite", "split", "spoon", "sport", "spray", "squad", "stack", "staff",
            "stage", "stain", "stake", "stall", "stand", "stare", "stark", "start",
            "state", "steal", "steam", "steel", "steep", "steer", "stick", "stiff",
            "still", "stock", "stone", "store", "storm", "story", "stove", "strap",
            "straw", "strip", "stuck", "study", "stuff", "style", "sugar", "suite",
            "super", "surge", "swear", "sweep", "sweet", "swift", "swing", "table",
            "teach", "teeth", "tempo", "tense", "tenth", "their", "there", "these",
            "thick", "thing", "think", "third", "those", "three", "throw", "thumb",
            "tiger", "tight", "timer", "tired", "title", "toast", "today", "token",
            "topic", "total", "touch", "tough", "towel", "tower", "toxic", "trace",
            "track", "trade", "trail", "train", "trait", "treat", "trend", "trial",
            "tribe", "trick", "tried", "truck", "truly", "trunk", "trust", "truth",
            "tumor", "twice", "twist", "ultra", "uncle", "under", "union", "unity",
            "until", "upper", "upset", "urban", "usage", "usual", "utter", "value",
            "valve", "vapor", "vault", "verse", "video", "vigor", "viral", "virus",
            "visit", "vista", "vital", "vivid", "vocal", "voice", "voter", "wafer",
            "wagon", "waste", "watch", "water", "weary", "weave", "weigh", "weird",
            "whale", "wheat", "wheel", "where", "which", "while", "white", "whole",
            "whose", "witch", "woman", "women", "world", "worry", "worse", "worst",
            "worth", "would", "wound", "wrath", "write", "wrong", "wrote", "yacht",
            "yield", "young", "youth", "zebra", "abroad", "absorb", "accent",
            "access", "accord", "accuse", "across", "action", "active", "actual",
            "advise", "affect", "afford", "afraid", "agency", "almost", "always",
            "amount", "animal", "annual", "answer", "anyone", "anyway", "appeal",
            "appear", "arcade", "argued", "around", "arrest", "arrive", "aspect",
            "assure", "attach", "attack", "attend", "author", "autumn", "avenue",
            "awaken", "ballot", "barely", "barrel", "battle", "beauty", "became",
            "before", "behalf", "behind", "belief", "belong", "better", "beyond",
            "bitter", "borrow", "bottle", "bounce", "branch", "breeze", "bridge",
            "bright", "broken", "bronze", "burden", "button", "cactus", "candle",
            "cannon", "canvas", "castle", "casual", "cattle", "caught", "center",
            "cereal", "charge", "cherry", "choice", "choose", "chrome", "circle",
            "client", "closet", "coffee", "column", "combat", "comedy", "commit",
            "common", "copper", "cotton", "coward", "create", "credit", "crisis",
            "custom", "damage", "danger", "debate", "decade", "decide", "defeat",
            "defend", "define", "degree", "demand", "depend", "deputy", "desert",
            "design", "desire", "detail", "detect", "device", "devote", "differ",
            "direct", "divide", "dollar", "domain", "double", "during", "easily",
            "editor", "effect", "effort", "either", "empire", "enable", "endure",
            "engage", "engine", "enough", "entire", "escape", "ethics", "evolve",
            "exceed", "except", "excuse", "expand", "expect", "expert", "export",
            "extend", "fabric", "factor", "fallen", "family", "famous", "farmer",
            "father", "figure", "filter", "finger", "finish", "flavor", "flight",
            "follow", "forget", "formal", "foster", "freeze", "frozen", "future",
            "galaxy", "garden", "gather", "gender", "gentle", "global", "golden",
            "gossip", "govern", "gravel", "ground", "growth", "harbor", "harder",
            "health", "heaven", "height", "hidden", "hunger", "hunter", "hybrid",
            "impact", "import", "income", "indeed", "inject", "insect", "inside",
            "intact", "intend", "invest", "island", "itself", "joyful", "junior",
            "jungle", "launch", "lawyer", "leader", "league", "legend", "length",
            "letter", "liquid", "listen", "little", "lively", "longer", "lovely",
            "luxury", "manner", "market", "master", "matter", "meadow", "medium",
            "member", "mental", "method", "mirror", "modern", "modest", "moment",
            "monkey", "mother", "murder", "museum", "mutual", "myself", "narrow",
            "nation", "native", "nature", "nearly", "needle", "nobody", "notice",
            "obtain", "office", "online", "option", "orange", "origin", "output",
            "palace", "parent", "partly", "patent", "patrol", "people", "period",
            "permit", "person", "phrase", "pirate", "planet", "plenty", "pocket",
            "police", "policy", "portal", "potato", "prefer", "pretty", "prince",
            "prison", "profit", "proper", "public", "purple", "puzzle", "rabbit",
            "random", "reason", "recall", "recent", "recipe", "record", "reduce",
            "reform", "region", "remain", "remove", "repair", "repeat", "report",
            "rescue", "resist", "result", "return", "reveal", "review", "reward",
            "rhythm", "rising", "rocket", "rotate", "safety", "salmon", "sample",
            "school", "screen", "search", "second", "sector", "secure", "select",
            "senior", "series", "settle", "severe", "signal", "silent", "silver",
            "simple", "singer", "single", "sister", "soccer", "social", "source",
            "speech", "spring", "square", "stable", "stream", "street", "stress",
            "strike", "string", "strong", "submit", "subtle", "sudden", "suffer",
            "summer", "supply", "surely", "survey", "switch", "symbol", "system",
            "talent", "target", "temple", "tender", "tennis", "theory", "though",
            "thread", "threat", "throne", "tissue", "tongue", "toward", "treaty",
            "tunnel", "turkey", "typing", "unable", "unique", "unless", "unlike",
            "update", "useful", "valley", "varied", "verbal", "vessel", "victim",
            "virtue", "vision", "volume", "wander", "wealth", "weapon", "weekly",
            "weight", "widely", "window", "winner", "winter", "wonder", "wooden",
            "worker", "worthy", "writer", "yellow", "zombie", "abandon", "absence",
            "account", "achieve", "acquire", "address", "advance", "alcohol",
            "analyze", "ancient", "another", "anxiety", "archive", "arrange",
            "article", "assault", "attempt", "attract", "auction", "average",
            "awesome", "balance", "bedroom", "believe", "billion", "breathe",
            "brother", "burning", "cabinet", "capable", "capital", "captain",
            "capture", "careful", "century", "certain", "channel", "chapter",
            "charity", "climate", "collect", "complex", "concept", "concern",
            "connect", "content", "control", "convert", "courage", "culture",
            "curious", "current", "curtain", "decided", "declare", "defense",
            "density", "destroy", "develop", "digital", "disease", "dismiss",
            "display", "distant", "dolphin", "dynamic", "eastern", "economy",
            "element", "embrace", "emotion", "emperor", "enforce", "enhance",
            "episode", "exactly", "examine", "example", "excited", "execute",
            "exhibit", "expense", "explain", "explore", "express", "extreme",
            "failure", "fantasy", "fashion", "feeling", "fiction", "finally",
            "finding", "foreign", "forever", "forward", "freedom", "funding",
            "general", "genuine", "gravity", "greatly", "growing", "handful",
            "harmony", "helpful", "history", "holiday", "hostile", "husband",
            "illegal", "illness", "imagine", "improve", "include", "initial",
            "inspire", "install", "involve", "journey", "kingdom", "largely",
            "leading", "leather", "library", "limited", "located", "machine",
            "magical", "managed", "manager", "meaning", "meeting", "mention",
            "minimum", "miracle", "missing", "mixture", "monitor", "monthly",
            "morning", "mystery", "neither", "network", "nothing", "obvious",
            "offense", "officer", "opinion", "organic", "outside", "passage",
            "patient", "pattern", "payment", "perform", "perhaps", "picture",
            "popular", "possess", "poverty", "present", "prevent", "primary",
            "privacy", "problem", "process", "product", "program", "project",
            "promise", "promote", "provide", "publish", "qualify", "quality",
            "quarter", "quickly", "quietly", "radical", "rapidly", "realize",
            "receive", "recover", "regular", "release", "replace", "require",
            "reserve", "respond", "restore", "revenue", "reverse", "revolve",
            "section", "sensory", "servant", "service", "session", "several",
            "silence", "society", "soldier", "someone", "sponsor", "stadium",
            "strange", "subject", "success", "suggest", "sunrise", "support",
            "suppose", "surface", "survive", "tension", "texture", "through",
            "torture", "tourism", "tragedy", "trading", "traffic", "trouble",
            "typical", "unclear", "uncover", "uniform", "unknown", "unusual",
            "upgrade", "venture", "veteran", "victory", "village", "visible",
            "website", "welcome", "western", "whether", "without", "witness",
            "working", "written", "younger", "absolute", "abstract", "academic",
            "accurate", "activity", "actually", "addition", "adequate", "advanced",
            "alphabet", "although", "analysis", "announce", "anything", "anywhere",
            "apparent", "appetite", "approach", "approval", "argument", "artistic",
            "assembly", "audience", "backbone", "backward", "balanced", "baseline",
            "bathroom", "behavior", "birthday", "boundary", "business", "calendar",
            "campaign", "category", "ceremony", "champion", "chemical", "civilian",
            "clinical", "coherent", "collapse", "colonial", "colorful", "commerce",
            "complete", "compound", "conclude", "conflict", "congress", "consider",
            "contrast", "convince", "creative", "creature", "criminal", "critical",
            "currency", "customer", "database", "daughter", "deadline", "decision",
            "delivery", "describe", "dialogue", "directly", "disaster", "discover",
            "document", "domestic", "dominant", "downtown", "duration", "educated",
            "electron", "elevator", "eligible", "emerging", "emphasis", "employed",
            "energize", "enormous", "evaluate", "everyone", "evidence", "explicit",
            "familiar", "feedback", "festival", "flexible", "football", "forensic",
            "fraction", "frequent", "frontier", "function", "generate", "generous",
            "globally", "graceful", "grateful", "guardian", "guidance", "happened",
            "hardware", "headline", "heritage", "homework", "hospital", "identify",
            "illusion", "imperial", "incident", "increase", "industry", "informal",
            "innocent", "instance", "interact", "interest", "internal", "interval",
            "intimate", "invasion", "isolated", "language", "launched", "learning",
            "literacy", "location", "material", "maximize", "majority", "maritime",
            "medicine", "medieval", "minimize", "multiply", "negative", "northern",
            "numerous", "obstacle", "occasion", "official", "opposite", "ordinary",
            "organize", "pandemic", "parallel", "passport", "patience", "peaceful",
            "personal", "platform", "pleasant", "politics", "position", "positive",
            "powerful", "practice", "pregnant", "presence", "pressure", "priority",
            "prisoner", "properly", "property", "proposal", "province", "purchase",
            "question", "rational", "reaction", "recently", "redirect", "referred",
            "relative", "relevant", "religion", "remember", "research", "resource",
            "response", "rhetoric", "rotation", "scenario", "schedule", "security",
            "sequence", "shortage", "sidewalk", "simulate", "skeleton", "snapshot",
            "software", "sometime", "southern", "specific", "spectrum", "spending",
            "standard", "standing", "strategy", "strength", "struggle", "studying",
            "suddenly", "suitable", "sunlight", "supposed", "surprise", "survival",
            "symbolic", "sympathy", "syndrome", "together", "tomorrow", "transfer",
            "treasure", "triangle", "ultimate", "universe", "unlikely", "valuable",
            "variable", "velocity", "violence", "wireless", "yourself"
    );

    private List<String> shuffled = new ArrayList<>();
    private int currentIndex = 0;
    private boolean isFlashing = false;
    private boolean gameOver = false;
    private int streak = 0;
    private int wordsLeft = 30;
    private static final int STREAK_TARGET = 5;
    private static final long TIMER_MS = 30000;
    private ValueAnimator timerAnimator;
    private int fullWidth = 0;
    private View timerFill;
    private EditText editInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) { // pamatuje si stav aplikace treba po otoceni mobilu
        super.onCreate(savedInstanceState); // nahodi systemovy zaklad obrazovky
        setContentView(R.layout.activity_lesson1); // vezme vzhled z xml a hodi ho na displej

        TextView wordDisplay      = findViewById(R.id.wordDisplay); // najde na displeji misto pro hledane slovo
        editInput                 = findViewById(R.id.editInput); // najde okno kam uzivatel tuka pismenka
        timerFill                 = findViewById(R.id.timerFill); // propoji kod s pruhem co ukazuje cas
        TextView streakDisplay    = findViewById(R.id.streakDisplay); // textovka pro zobrazeni aktualni serie
        TextView wordsLeftDisplay = findViewById(R.id.wordsLeftDisplay); // text co ukazuje kolik slov zbyva

        shuffled = new ArrayList<>(words);
        Collections.shuffle(shuffled); // - nahodne zamichani poradi slov
        currentIndex = 0;
        wordsLeft = 30;
        wordDisplay.setText(shuffled.get(currentIndex));
        streakDisplay.setText(String.valueOf(STREAK_TARGET));
        wordsLeftDisplay.setText("Left: " + wordsLeft);

        editInput.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE); // - vynuceni vyskoceni klavesnice hned po startu

        timerFill.post(() -> { // - ceka az se vykresli ui aby slo zmerit sirku pro casovac
            fullWidth = timerFill.getWidth();
            startTimer();
        });

        editInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (isFlashing || gameOver) return; // - blokace psani pri animaci nebo konci hry
                String typed  = s.toString();
                String target = shuffled.get(currentIndex);

                if (typed.equals(target)) {
                    isFlashing = true;
                    streak++;
                    wordsLeft--;
                    streakDisplay.setText(String.valueOf(STREAK_TARGET - streak));
                    wordsLeftDisplay.setText("Left: " + wordsLeft);
                    editInput.setBackgroundResource(R.drawable.btn_correct);

                    if (streak >= STREAK_TARGET) {
                        streak = 0;
                        streakDisplay.setText(String.valueOf(STREAK_TARGET));
                        resetTimer(); // - po 5 spravnych slovech se doplni cas
                    }

                    if (wordsLeft <= 0) {
                        gameOver = true;
                        if (timerAnimator != null) timerAnimator.cancel();
                        new Handler(Looper.getMainLooper()).postDelayed(
                                () -> showCompletedDialog(), 500); // - zobrazeni vyhry - pul vterinove zpozdeni pro plynulost
                        return;
                    }

                    new Handler(Looper.getMainLooper()).postDelayed(() -> { // - prepnuti na dalsi slovo s vizualni pauzou
                        currentIndex = (currentIndex + 1) % shuffled.size();
                        wordDisplay.setText(shuffled.get(currentIndex));
                        editInput.setText("");
                        editInput.setBackgroundResource(R.drawable.btn_keyboard);
                        isFlashing = false;
                    }, 400);
                    return;
                }

                if (!target.startsWith(typed)) { // - detekce preklepu hned na zacatku slova
                    isFlashing = true;
                    streak = 0;
                    streakDisplay.setText(String.valueOf(STREAK_TARGET));
                    editInput.setBackgroundResource(R.drawable.btn_wrong);
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        editInput.setText("");
                        editInput.setBackgroundResource(R.drawable.btn_keyboard);
                        isFlashing = false;
                    }, 400);
                }
            }
        });
    }

    private void startTimer() {
        timerAnimator = ValueAnimator.ofInt(fullWidth, 0); // - animace co plynule zmensi hodnotu z max do nuly
        timerAnimator.setDuration(TIMER_MS);
        timerAnimator.setInterpolator(new LinearInterpolator());
        timerAnimator.addUpdateListener(animation -> {
            int val = (int) animation.getAnimatedValue();
            ViewGroup.LayoutParams params = timerFill.getLayoutParams();
            params.width = val;
            timerFill.setLayoutParams(params); // - prubezne zmensovani sirky casovace
        });
        timerAnimator.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                if (!isFinishing() && !gameOver && (int) timerAnimator.getAnimatedValue() == 0) { // - overeni ze cas opravdu vyprsel a hra se zrovna nevypina
                    showTimesUpDialog();
                }
            }
        });
        timerAnimator.start();
    }

    private void resetTimer() {
        if (timerAnimator != null) timerAnimator.cancel();
        ViewGroup.LayoutParams params = timerFill.getLayoutParams();
        params.width = fullWidth;
        timerFill.setLayoutParams(params);
        startTimer();
    }

    private void showCompletedDialog() {
        getSharedPreferences("progress", MODE_PRIVATE)
                .edit().putInt("unlocked", 2).apply(); // - trvale ulozeni do mobilu ze je druha lekce odemcena

        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_completed);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent); // - smazani defaultniho pozadi aby bily okraj dialogu nebyl videt
        }

        ((TextView) dialog.findViewById(R.id.txtCompleted)).setText("Lesson 1");

        dialog.findViewById(R.id.btnContinue).setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        dialog.show();
    }

    private void showTimesUpDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_timesup);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        dialog.findViewById(R.id.btnTryAgain).setOnClickListener(v -> {
            dialog.dismiss();
            finish();
            startActivity(getIntent()); // - rychle restartovani cele obrazovky
        });

        dialog.findViewById(R.id.btnBackToMenu).setOnClickListener(v -> {
            dialog.dismiss();
            finish();
        });

        dialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timerAnimator != null) timerAnimator.cancel(); // - uklid animace z pameti kdyz se obrazovka zavre
    }
}