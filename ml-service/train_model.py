import pandas as pd
import joblib
from pathlib import Path
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from sklearn.linear_model import LogisticRegression
from sklearn.metrics import accuracy_score, confusion_matrix, classification_report, roc_auc_score

BASE = Path(__file__).resolve().parent
DATA_PATH = BASE / "data" / "diabetes.csv"

columns = [
    "Pregnancies", "Glucose", "BloodPressure",
    "SkinThickness", "Insulin", "BMI",
    "DiabetesPedigreeFunction", "Age", "Outcome"
]

df = pd.read_csv(DATA_PATH, header=None, names=columns)

X = df.drop("Outcome", axis=1)
y = df["Outcome"]

# Replace medically impossible zero values with column medians.
zero_columns = ["Glucose", "BloodPressure", "SkinThickness", "Insulin", "BMI"]
X[zero_columns] = X[zero_columns].replace(0, float("nan"))
X[zero_columns] = X[zero_columns].fillna(X[zero_columns].median())

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42, stratify=y
)

scaler = StandardScaler()
X_train_scaled = scaler.fit_transform(X_train)
X_test_scaled = scaler.transform(X_test)

model = LogisticRegression(max_iter=1000, random_state=42)
model.fit(X_train_scaled, y_train)

predictions = model.predict(X_test_scaled)
probabilities = model.predict_proba(X_test_scaled)[:, 1]

joblib.dump(model, BASE / "model.pkl")
joblib.dump(scaler, BASE / "scaler.pkl")

print("Model and scaler saved successfully!")
print("Dataset shape:", df.shape)
print("Accuracy:", round(accuracy_score(y_test, predictions), 4))
print("ROC-AUC:", round(roc_auc_score(y_test, probabilities), 4))
print("Confusion matrix:\n", confusion_matrix(y_test, predictions))
print("\nClassification report:\n", classification_report(y_test, predictions))
