
from pathlib import Path
import joblib
import numpy as np
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

BASE = Path(__file__).resolve().parent

FEATURES = [
    "pregnancies", "glucose", "blood_pressure",
    "skin_thickness", "insulin", "bmi",
    "diabetes_pedigree_function", "age"
]

app = FastAPI(
    title="Diabetes Risk Prediction API",
    description="Educational prototype only; not for diagnosis."
)

model = None
scaler = None

class Inputs(BaseModel):
    pregnancies: float = Field(ge=0, le=20)
    glucose: float = Field(ge=0, le=300)
    blood_pressure: float = Field(ge=0, le=200)
    skin_thickness: float = Field(ge=0, le=100)
    insulin: float = Field(ge=0, le=1000)
    bmi: float = Field(ge=0, le=100)
    diabetes_pedigree_function: float = Field(ge=0, le=5)
    age: float = Field(ge=1, le=120)

@app.on_event("startup")
def startup():
    global model, scaler

    model_path = BASE / "model.pkl"
    scaler_path = BASE / "scaler.pkl"

    if not model_path.exists() or not scaler_path.exists():
        raise RuntimeError("Trained model or scaler file is missing.")

    model = joblib.load(model_path)
    scaler = joblib.load(scaler_path)

@app.get("/health")
def health():
    return {
        "status": "ok",
        "model_mode": "pima-trained-logistic-regression",
        "warning": "Educational use only; not for clinical diagnosis."
    }

@app.post("/predict")
def predict(p: Inputs):
    try:
        values = [[getattr(p, key) for key in FEATURES]]
        x = scaler.transform(np.array(values))
        probability = float(model.predict_proba(x)[0, 1])

        return {
            "prediction": int(probability >= 0.5),
            "probability": probability,
            "modelMode": "pima-trained-logistic-regression",
            "message": "Educational risk estimate only; not a medical diagnosis."
        }
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))
