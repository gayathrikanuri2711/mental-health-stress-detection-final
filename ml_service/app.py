"""
Mental Health Stress Detection - FastAPI Microservice
Exposes REST endpoints for real-time stress analysis, adaptive questioning, and coping recommendations.
"""

from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field
from typing import List, Optional
import uvicorn
import os

from model import predict_stress, get_adaptive_question, get_model

app = FastAPI(
    title="Mental Health Stress Detection ML Service",
    description="NLP & Machine Learning microservice for stress classification, sentiment analysis, and adaptive dialogue flow.",
    version="1.0.0"
)

# Enable CORS for local Spring Boot backend and React frontend
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

class StressPredictRequest(BaseModel):
    text: str = Field(..., description="User message or journal text for stress analysis")

class StressPredictResponse(BaseModel):
    stressScore: float
    stressCategory: str
    sentiment: str
    sentimentScore: float
    detectedTriggers: List[str]
    cognitiveDistortion: Optional[str] = None
    confidence: float

class AdaptiveQuestionRequest(BaseModel):
    stressCategory: str
    detectedTriggers: List[str] = []
    turnCount: int = 1

class AdaptiveQuestionResponse(BaseModel):
    prompt: str
    suggestedReplies: List[str]

class CopingRecommendationRequest(BaseModel):
    stressCategory: str
    detectedTriggers: List[str] = []

@app.on_event("startup")
def startup_event():
    # Ensure model is initialized or preloaded
    get_model()
    print("ML Microservice initialized and model loaded successfully.")

@app.get("/health")
def health_check():
    return {
        "status": "UP",
        "service": "Mental Health ML Stress Detection",
        "version": "1.0.0"
    }

@app.post("/predict-stress", response_model=StressPredictResponse)
def handle_predict_stress(req: StressPredictRequest):
    try:
        result = predict_stress(req.text)
        return result
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Inference error: {str(e)}")

@app.post("/adaptive-question", response_model=AdaptiveQuestionResponse)
def handle_adaptive_question(req: AdaptiveQuestionRequest):
    try:
        prompt = get_adaptive_question(req.stressCategory, req.detectedTriggers, req.turnCount)
        
        # Suggested quick reply chips for interactive UI
        if req.stressCategory in ["HIGH", "SEVERE"]:
            replies = [
                "I need a moment to breathe",
                "I'm feeling overwhelmed",
                "Can you guide me through an exercise?",
                "I'd like to talk more about this"
            ]
        elif req.stressCategory == "MODERATE":
            replies = [
                "I'm feeling a bit stressed",
                "Work has been hectic",
                "I need to organize my priorities",
                "I'm doing okay, just tired"
            ]
        else:
            replies = [
                "Feeling peaceful today",
                "Had a productive morning",
                "Grateful for today",
                "Ready for new challenges"
            ]
            
        return {
            "prompt": prompt,
            "suggestedReplies": replies
        }
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Adaptive prompt error: {str(e)}")

@app.post("/recommend-interventions")
def handle_recommend_interventions(req: CopingRecommendationRequest):
    """
    Returns prioritized coping interventions matching the stress level and trigger domain.
    """
    cat = req.stressCategory.upper()
    if cat == "SEVERE":
        return [
            {"type": "BREATHING_478", "priority": 1, "title": "4-7-8 Deep Calming Breath", "duration": 3},
            {"type": "EMERGENCY_SOS", "priority": 2, "title": "Emergency Crisis Support", "duration": 0},
            {"type": "GROUNDING_54321", "priority": 3, "title": "5-4-3-2-1 Sensory Grounding", "duration": 5}
        ]
    elif cat == "HIGH":
        return [
            {"type": "BREATHING_478", "priority": 1, "title": "4-7-8 Deep Calming Breath", "duration": 3},
            {"type": "GROUNDING_54321", "priority": 2, "title": "5-4-3-2-1 Sensory Grounding", "duration": 5},
            {"type": "SOUNDSCAPE", "priority": 3, "title": "Calming Forest Soundscape", "duration": 10}
        ]
    elif cat == "MODERATE":
        return [
            {"type": "GROUNDING_54321", "priority": 1, "title": "Mindful Grounding", "duration": 5},
            {"type": "SOUNDSCAPE", "priority": 2, "title": "Ocean Waves Ambience", "duration": 8},
            {"type": "BREATHING_478", "priority": 3, "title": "Box Breathing Pacing", "duration": 4}
        ]
    else:
        return [
            {"type": "SOUNDSCAPE", "priority": 1, "title": "Gentle Rainfall Ambience", "duration": 10},
            {"type": "MINDFULNESS", "priority": 2, "title": "Gratitude Reflection", "duration": 5}
        ]

if __name__ == "__main__":
    port = int(os.environ.get("PORT", 8000))
    uvicorn.run(app, host="0.0.0.0", port=port)