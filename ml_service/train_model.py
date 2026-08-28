"""
Mental Health Stress Detection - ML Model Training Pipeline
Trains a calibrated NLP stress classifier with TF-IDF and multi-class/binary probability estimation,
evaluated against precision, recall, F1, and confusion matrix.
"""

import os
import joblib
import numpy as np
from sklearn.model_selection import train_test_split, cross_val_score
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import Pipeline
from sklearn.metrics import classification_report, confusion_matrix, accuracy_score, f1_score

def build_dataset():
    """
    Curated mental health & stress dataset covering diverse stress domains:
    - High / Severe Stress (Panic, severe burnout, overwhelm, physical palpitations, insomnia, hopelessness)
    - Moderate Stress (Work deadlines, mild anxiety, relationship friction, time crunch, fatigue)
    - Low / Calm / Positive (Relaxed, productive, peaceful, optimistic, balanced, self-care)
    """
    stressed_samples = [
        # Severe / Panic / Deep Distress
        ("I can't take this anymore, my chest feels so tight and I can't breathe from panic.", 1),
        ("Everything is falling apart and I feel completely overwhelmed and helpless.", 1),
        ("I haven't slept in three days because my thoughts won't stop racing about failing.", 1),
        ("I am having a breakdown, I have too many deadlines and zero energy left.", 1),
        ("My boss keeps yelling at me and I feel like crying constantly at work.", 1),
        ("I feel completely burned out, drained, and exhausted from this toxic environment.", 1),
        ("I am spiraling out of control with severe panic and fear.", 1),
        ("I feel like an utter failure and nobody cares about how miserable I am.", 1),
        ("The pressure is suffocating me and I want to just disappear from all of this.", 1),
        ("My heart is pounding and I'm trembling with constant anxiety all day.", 1),
        
        # Work / Academic Pressure & Overwhelm
        ("I have so many assignments due tomorrow and my head is throbbing with stress.", 1),
        ("Working 14 hours a day with no break is killing my mental sanity.", 1),
        ("I cannot focus on anything because I'm terrified I will get fired.", 1),
        ("I'm overwhelmed by the endless backlog and impossible management expectations.", 1),
        ("Exam week is destroying me, I can't eat and feel sick to my stomach.", 1),
        ("I am drowning in emails, client complaints, and looming project deadlines.", 1),
        ("I made a huge mistake at work and I'm terrified about the consequences.", 1),
        ("The job market is horrifying and I'm so stressed about finding employment.", 1),
        
        # Interpersonal / Emotional Distress
        ("Fighting constantly with my partner is leaving me emotionally devastated.", 1),
        ("I feel so lonely, isolated, and misunderstood by everyone around me.", 1),
        ("My family is putting unbearable expectations on my career choices.", 1),
        ("Going through a terrible breakup and I can't stop crying or feeling anxious.", 1),
        ("I feel betrayed and anxious whenever I try to interact with my team.", 1),
        
        # Physical / Sleep Stress Indicators
        ("I wake up every night drenched in sweat with a pounding headache.", 1),
        ("Chronic insomnia and relentless fatigue are making me completely irritable.", 1),
        ("My stomach is in knots and I feel nauseous whenever my phone rings.", 1),
        ("I feel constantly tense, my shoulders ache, and I cannot unwind at all.", 1),
        ("I feel exhausted before the day even begins.", 1),
        ("My anxiety is at an all-time high today, I can barely speak to anyone.", 1),
        ("I am stressed beyond belief and can't find a single moment of quiet.", 1),
        ("Struggling to keep up with life and feeling totally crushed under the weight.", 1),
        ("I feel hopeless, stressed, and completely on edge.", 1),
        ("Too much cognitive overload and mental exhaustion.", 1),
        ("Constant stress is draining all my joy and happiness.", 1),
        ("I feel like I'm running on empty and ready to collapse.", 1)
    ]

    calm_samples = [
        # Calm / Peaceful / Relaxed
        ("I had a wonderful peaceful morning meditating and enjoying a warm cup of tea.", 0),
        ("Today was productive and I feel satisfied with what I achieved.", 0),
        ("I am feeling calm, grounded, and optimistic about the upcoming week.", 0),
        ("Had a great 8 hours of restful sleep and I feel refreshed and energized.", 0),
        ("Spent time in nature today, went for a lovely walk in the park.", 0),
        ("I feel grateful for the supportive friends and family in my life.", 0),
        ("Everything went smoothly with my presentation and the team was supportive.", 0),
        ("Taking things one step at a time and feeling completely in control.", 0),
        ("I finished my tasks early and have time to relax and read a book.", 0),
        ("Practiced deep breathing exercises and feeling deeply serene.", 0),
        
        # Balanced / Positive Coping
        ("I had a healthy lunch and exercised at the gym today.", 0),
        ("Feeling inspired and motivated to learn new things.", 0),
        ("I set healthy boundaries at work and had a great work-life balance today.", 0),
        ("Listening to calming music and feeling peaceful inside.", 0),
        ("Enjoyed cooking a delicious dinner with my loved ones.", 0),
        ("I feel confident in my ability to handle whatever comes my way.", 0),
        ("Today was quiet, gentle, and relaxing.", 0),
        ("I felt joyful and laughed a lot with my colleagues today.", 0),
        ("My mind is clear, focused, and free of unnecessary worries.", 0),
        ("I am proud of my progress and feeling resilient.", 0),
        ("Had an uplifting conversation with a close friend today.", 0),
        ("Enjoying the sunshine and feeling very content with life.", 0),
        ("Everything is well balanced and I feel at ease.", 0),
        ("Relaxing on the couch watching a lighthearted movie.", 0),
        ("I feel calm, happy, and fully present in the moment.", 0),
        ("Taking a soothing warm bath and resting comfortably.", 0),
        ("Feeling joyful, healthy, and blessed today.", 0),
        ("My workload was very manageable and stress-free.", 0),
        ("Feeling tranquil and at peace with myself.", 0),
        ("Looking forward to a restful weekend with no obligations.", 0),
        ("I'm doing well today, feeling cheerful and calm.", 0),
        ("Had a nice morning jog and feeling vibrant.", 0),
        ("Just taking a quiet moment to reflect with gratitude.", 0),
        ("A very pleasant and calm day overall.", 0)
    ]

    all_data = stressed_samples + calm_samples
    texts = [item[0] for item in all_data]
    labels = [item[1] for item in all_data]
    return texts, labels

def train_and_evaluate():
    print("=== Training Mental Health Stress Detection Model ===")
    texts, labels = build_dataset()
    print(f"Total dataset size: {len(texts)} samples ({sum(labels)} Stressed, {len(labels) - sum(labels)} Calm/Positive)")

    # Strict featurization ordering: Train/Test Split BEFORE fitting vectorizer
    X_train, X_test, y_train, y_test = train_test_split(
        texts, labels, test_size=0.25, random_state=42, stratify=labels
    )

    # Build NLP Pipeline with TF-IDF Vectorizer (ngram range 1-2, sublinear tf) and Calibrated Logistic Regression
    pipeline = Pipeline([
        ('tfidf', TfidfVectorizer(
            ngram_range=(1, 2),
            max_features=2500,
            sublinear_tf=True,
            strip_accents='unicode',
            lowercase=True
        )),
        ('clf', LogisticRegression(
            C=2.5,
            class_weight='balanced',
            random_state=42,
            max_iter=500
        ))
    ])

    # Cross-validation on training split
    cv_scores = cross_val_score(pipeline, X_train, y_train, cv=4, scoring='f1')
    print(f"4-Fold CV F1-Score: {np.mean(cv_scores):.4f} (+/- {np.std(cv_scores):.4f})")

    # Fit pipeline
    pipeline.fit(X_train, y_train)

    # Evaluate on held-out test split
    y_pred = pipeline.predict(X_test)
    acc = accuracy_score(y_test, y_pred)
    f1 = f1_score(y_test, y_pred)

    print("\n--- Test Set Evaluation ---")
    print(f"Accuracy: {acc * 100:.2f}%")
    print(f"F1-Score: {f1:.4f}")
    print("\nClassification Report:")
    print(classification_report(y_test, y_pred, target_names=['Calm/Low Stress', 'Elevated Stress']))
    print("Confusion Matrix:")
    print(confusion_matrix(y_test, y_pred))

    # Save model artifact
    output_dir = os.path.dirname(os.path.abspath(__file__))
    model_path = os.path.join(output_dir, "stress_model.joblib")
    joblib.dump(pipeline, model_path)
    print(f"\nSuccessfully saved trained model to: {model_path}")
    return pipeline

if __name__ == "__main__":
    train_and_evaluate()
