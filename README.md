# Diabetes Risk Prediction System — Hybrid Java + Python

**Stack:** Java 17, Spring Boot, Thymeleaf, REST, Python FastAPI, scikit-learn Logistic Regression, MySQL 8, JDBC/JPA.

**Medical disclaimer:** Educational prototype, not a diagnostic tool. The included model is trained on generated synthetic data solely so the demo runs. It has no clinical validity. Do not claim clinical accuracy or use predictions for care.

## Run (Windows)
1. Install JDK 17+, Maven 3.9+, Python 3.10+, Docker Desktop.
2. From project root run `docker compose up -d mysql`.
3. Terminal 1: `cd ml-service`; `python -m venv .venv`; `.venv\Scripts\activate`; `pip install -r requirements.txt`; `uvicorn app:app --reload --port 8000`.
4. Terminal 2: `cd java-app`; `mvn spring-boot:run`.
5. Open **http://localhost:8080**. Python API docs: http://localhost:8000/docs.

## macOS/Linux Python activation
Use `source .venv/bin/activate` instead of the Windows activation command.

## Flow
Browser form → Spring Boot validates request → Java calls Python `/predict` → Python scales inputs and runs Logistic Regression → Java saves result in MySQL → browser displays the estimate. `/history` shows saved records.

## Use your original trained ML model
Place compatible `model.pkl` and `scaler.pkl` in `ml-service/`. They must use feature order: `Pregnancies, Glucose, BloodPressure, SkinThickness, Insulin, BMI, DiabetesPedigreeFunction, Age`. Alternatively add a properly licensed Pima-style `ml-service/data/diabetes.csv` with those columns plus `Outcome`, then run `python train_model.py`. This prints held-out accuracy and ROC-AUC and saves the artifacts. Evaluate carefully before reporting results.

## MySQL
Docker exposes port 3306. Database: `diabetes_db`; user: `diabetes_user`; password: `diabetes123` (local demo credentials only). Spring JPA creates/updates `prediction_history` automatically. For non-Docker MySQL, create that database and adjust `java-app/src/main/resources/application.properties`.

## Troubleshooting
- Python unavailable: start Uvicorn and check `http://localhost:8000/health`.
- MySQL connection error: check Docker container with `docker ps`; wait for MySQL startup.
- Java error: check `java -version` and `mvn -version`; use JDK 17 or 21.
- Port conflict: change `server.port` or `ml.service.url` in `application.properties` and corresponding Uvicorn port.
