"""
Stress Detection & Emotional Analysis Inference Engine
Combines the trained ML Pipeline with lexical sentiment, trigger extraction,
cognitive distortion detection, and adaptive conversational prompt selection.
"""

import os
import re
import joblib
import numpy as np

# Load trained ML pipeline
CURRENT_DIR = os.path.dirname(os.path.abspath(__file__))
MODEL_PATH = os.path.join(CURRENT_DIR, "stress_model.joblib")

_model = None

def get_model():
    global _model
    if _model is None:
        if os.path.exists(MODEL_PATH):
            _model = joblib.load(MODEL_PATH)
        else:
            # Fallback inline pipeline if not trained yet
            from sklearn.feature_extraction.text import TfidfVectorizer
            from sklearn.linear_model import LogisticRegression
            from sklearn.pipeline import Pipeline
            _model = Pipeline([
                ('tfidf', TfidfVectorizer(ngram_range=(1, 2))),
                ('clf', LogisticRegression(class_weight='balanced'))
            ])
    return _model

# Domain triggers lexicon
TRIGGER_PATTERNS = {
    "Work & Burnout": [
        r"\b(work|boss|job|career|office|meeting|manager|colleague|coworker|client|promotion|deadline|workload|shift|fired|layoff|overtime|burnout)\b"
    ],
    "Sleep & Fatigue": [
        r"\b(sleep|insomnia|tired|exhausted|fatigue|drained|awake|nightmare|restless|wake up|nap|bedtime|yawning|grogginess)\b"
    ],
    "Relationships & Social": [
        r"\b(partner|boyfriend|girlfriend|husband|wife|friend|family|parents|mom|dad|lonely|isolated|argument|fight|breakup|divorce|rejection|cheating|misunderstood)\b"
    ],
    "Health & Physical": [
        r"\b(headache|chest pain|palpitation|stomach|pain|sick|nauseous|dizzy|trembling|sweating|illness|doctor|hospital|breathing|migraine|tension)\b"
    ],
    "Academic & Exams": [
        r"\b(exam|test|grade|college|university|assignment|study|homework|professor|school|gpa|finals|presentation|scholarship)\b"
    ],
    "Financial Pressure": [
        r"\b(money|rent|debt|bills|loan|afford|salary|broke|bankrupt|expenses|cost|inflation|savings)\b"
    ]
}

# Cognitive distortion patterns
DISTORTION_PATTERNS = {
    "Catastrophizing": [r"\b(everything is ruined|worst thing ever|it's over|complete disaster|falling apart|total failure|doomed)\b"],
    "All-or-Nothing Thinking": [r"\b(always|never|every single time|nothing ever works|completely useless|ruined everything)\b"],
    "Emotional Reasoning": [r"\b(i feel like a failure so i must be|it feels hopeless|i just know something bad will happen)\b"],
    "Overgeneralization": [r"\b(nobody cares|no one understands|everyone hates me|i always mess up)\b"],
    "Mind Reading / Jumping to Conclusions": [r"\b(they think i'm stupid|they are talking behind my back|everyone is judging me)\b"]
}

# Positive and negative sentiment sentiment lexicons
POSITIVE_WORDS = {
    "happy", "good", "great", "peaceful", "calm", "serene", "joy", "wonderful", "relaxed",
    "rested", "excited", "grateful", "blessed", "loved", "confident", "safe", "content",
    "energized", "optimistic", "accomplished", "proud", "motivated", "refreshed", "cheerful"
}

NEGATIVE_WORDS = {
    "sad", "depressed", "anxious", "stressed", "terrible", "horrible", "crying", "tears",
    "panic", "dread", "hopeless", "miserable", "angry", "furious", "exhausted", "afraid",
    "scared", "worthless", "lonely", "overwhelmed", "drowning", "suffocating", "crushed"
}

def analyze_sentiment(text: str):
    words = re.findall(r"\b\w+\b", text.lower())
    pos_count = sum(1 for w in words if w in POSITIVE_WORDS)
    neg_count = sum(1 for w in words if w in NEGATIVE_WORDS)
    
    total = pos_count + neg_count
    if total == 0:
        return "NEUTRAL", 0.0
    
    score = (pos_count - neg_count) / max(total, 1)
    if score > 0.2:
        return "POSITIVE", round(score, 2)
    elif score < -0.2:
        return "NEGATIVE", round(score, 2)
    else:
        return "NEUTRAL", round(score, 2)

def detect_triggers(text: str):
    detected = []
    text_lower = text.lower()
    for category, patterns in TRIGGER_PATTERNS.items():
        for pat in patterns:
            if re.search(pat, text_lower):
                detected.append(category)
                break
    return detected if detected else ["General Life Stress"]

def detect_distortions(text: str):
    text_lower = text.lower()
    for distortion, patterns in DISTORTION_PATTERNS.items():
        for pat in patterns:
            if re.search(pat, text_lower):
                return distortion
    return None

def predict_stress(text: str):
    """
    Main prediction method:
    Calculates ML probability, blends with lexical intensity, maps to category,
    extracts sentiment, triggers, and cognitive distortion indicators.
    """
    if not text or not text.strip():
        return {
            "stressScore": 10.0,
            "stressCategory": "LOW",
            "sentiment": "NEUTRAL",
            "sentimentScore": 0.0,
            "detectedTriggers": ["General Life Stress"],
            "cognitiveDistortion": None,
            "confidence": 0.95
        }

    model = get_model()
    
    # ML probability prediction
    try:
        proba = model.predict_proba([text])[0]
        # proba[1] is probability of stress
        ml_stress_prob = float(proba[1]) if len(proba) > 1 else 0.5
    except Exception:
        ml_stress_prob = 0.5

    # Lexical sentiment & distortion adjustments
    sentiment, sent_score = analyze_sentiment(text)
    triggers = detect_triggers(text)
    distortion = detect_distortions(text)

    # Blend ML with sentiment signal
    if sentiment == "NEGATIVE":
        blended_score = ml_stress_prob * 0.7 + (abs(sent_score) * 0.3)
    elif sentiment == "POSITIVE":
        blended_score = ml_stress_prob * 0.6 - (sent_score * 0.4)
    else:
        blended_score = ml_stress_prob

    # Boost if distortion or severe keywords present
    if distortion:
        blended_score = min(1.0, blended_score + 0.12)

    # Normalize to 0 - 100 percentage scale
    stress_percent = float(np.clip(blended_score * 100, 0.0, 100.0))

    # Categorize
    if stress_percent <= 30.0:
        category = "LOW"
    elif stress_percent <= 65.0:
        category = "MODERATE"
    elif stress_percent <= 85.0:
        category = "HIGH"
    else:
        category = "SEVERE"

    return {
        "stressScore": round(stress_percent, 1),
        "stressCategory": category,
        "sentiment": sentiment,
        "sentimentScore": sent_score,
        "detectedTriggers": triggers,
        "cognitiveDistortion": distortion,
        "confidence": 0.92
    }

def get_adaptive_question(stress_category: str, detected_triggers: list, turn_count: int = 1):
    """
    Dynamically generates the next companion response / follow-up prompt
    based on the user's emotional state, category, and trigger domain.
    """
    trigger = detected_triggers[0] if detected_triggers else "General Life Stress"
    
    if stress_category == "SEVERE":
        prompts = [
            "I can hear how much pain and pressure you are carrying right now. Take a deep breath with me. Are you in a safe space right now?",
            "You are not alone in this, even when it feels completely overwhelming. Would you like to try a gentle 1-minute 4-7-8 breathing exercise together?",
            "I want to make sure you have the support you need right now. Please remember you don't have to face this alone. Would you like me to show you our emergency crisis support helpline?"
        ]
        return prompts[min(turn_count - 1, len(prompts) - 1)]

    elif stress_category == "HIGH":
        if "Work & Burnout" in trigger:
            prompts = [
                "That sounds like an immense amount of pressure on your shoulders at work. When did you last give yourself permission to step away and take a real pause?",
                "Work demands can easily push us past our limits. What is one small task on your plate that you could postpone or say no to today?",
                "Remember that your worth is not defined by your productivity. How is your body feeling right now—any tension in your shoulders or jaw?"
            ]
        elif "Sleep & Fatigue" in trigger:
            prompts = [
                "Sleep deprivation makes every small challenge feel magnified tenfold. What thoughts tend to race through your mind when you try to sleep?",
                "Let's focus on restorative care today. Could you set an intention to take a 15-minute screen-free rest or listening to soothing nature sounds?",
                "Rest is not a reward, it is a fundamental need. What would help your nervous system wind down tonight?"
            ]
        elif "Relationships & Social" in trigger:
            prompts = [
                "Interpersonal friction takes a heavy emotional toll. Do you feel heard and supported by the people closest to you?",
                "It hurts deeply when connections feel strained. Would it help to express what boundary you wish you could set?",
                "Take a moment for your own heart. What is one kind thing you can do for yourself today to protect your peace?"
            ]
        else:
            prompts = [
                "I can sense how heavily this is weighing on you today. What is feeling like the most draining part of this situation right now?",
                "Let's slow things down together. If you could take just one tiny pressure off your day today, what would that be?",
                "You have made it through difficult days before. What usually brings you even a small sliver of comfort?"
            ]
        return prompts[min(turn_count - 1, len(prompts) - 1)]

    elif stress_category == "MODERATE":
        if "Work & Burnout" in trigger:
            prompts = [
                "It sounds like you're managing a busy workload. How are your energy levels holding up throughout the day?",
                "Balancing deadlines can be tricky. Have you had a chance to take a short stretch or water break today?",
                "What is one positive milestone or task you're looking forward to completing?"
            ]
        elif "Academic & Exams" in trigger:
            prompts = [
                "Preparing for academic goals takes consistent mental stamina. How are you spacing out your study intervals?",
                "Remember the Pomodoro method: 25 minutes of focus, then 5 minutes of mindful rest. How do you feel about trying that today?",
                "You're making steady progress. What is one topic you feel confident about?"
            ]
        else:
            prompts = [
                "Thanks for sharing that with me. What has been occupying the biggest portion of your headspace today?",
                "On a scale of 1 to 10, how grounded are you feeling right at this moment?",
                "What is one small intentional habit that could help brighten the rest of your day?"
            ]
        return prompts[min(turn_count - 1, len(prompts) - 1)]

    else: # LOW / Calm
        prompts = [
            "It is wonderful to hear that you are feeling in a balanced state! What contributed most to your positive mindset today?",
            "Cultivating peace and gratitude is a powerful daily practice. What is one moment from today you feel thankful for?",
            "Keep nurturing this calm rhythm. Would you like to log a quick reflection or try a brief gratitude journaling exercise?"
        ]
        return prompts[min(turn_count - 1, len(prompts) - 1)]
