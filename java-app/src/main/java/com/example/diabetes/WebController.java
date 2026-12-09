
package com.example.diabetes;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class WebController {

    private final PredictionService predictionService;
    private final PredictionRepository repo;

    public WebController(
            PredictionService predictionService,
            PredictionRepository repo) {
        this.predictionService = predictionService;
        this.repo = repo;
    }

    // Homepage
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // Prediction API
    @PostMapping("/api/predict")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> predict(
            @RequestBody PatientInput p) {

        try {
            // Call Python FastAPI
            PythonPrediction x = predictionService.predict(p);

            // Create database record
            PredictionRecord r = new PredictionRecord();

            r.setPatientLabel(p.getPatientLabel());
            r.setPregnancies(p.getPregnancies());
            r.setGlucose(p.getGlucose());
            r.setBloodPressure(p.getBloodPressure());
            r.setSkinThickness(p.getSkinThickness());
            r.setInsulin(p.getInsulin());
            r.setBmi(p.getBmi());
            r.setDiabetesPedigreeFunction(
                    p.getDiabetesPedigreeFunction());
            r.setAge(p.getAge());

            r.setPrediction(
                    x.prediction() == 1
                    ? "Elevated model estimate"
                    : "Lower model estimate");

            r.setRiskProbability(x.probability());
            r.setModelMode(x.modelMode());

            // Save prediction in MySQL
            repo.save(r);

            return ResponseEntity.ok(
                    Map.of(
                            "prediction", r.getPrediction(),
                            "probability", r.getRiskProbability(),
                            "modelMode", r.getModelMode(),
                            "message", x.message()
                    )
            );

        } catch (Exception e) {

            // Print actual error in Java terminal
            e.printStackTrace();

            return ResponseEntity.status(503).body(
                    Map.of(
                            "error",
                            e.getClass().getSimpleName() + ": "
                            + String.valueOf(e.getMessage())
                    )
            );
        }
    }

    // Prediction history
    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("records", repo.findTop50ByOrderByCreatedAtDesc());
        return "history";
    }

    // History API
    @GetMapping("/api/history")
    @ResponseBody
    public List<PredictionRecord> getHistory() {
        return repo.findTop50ByOrderByCreatedAtDesc();
    }

    // Java and Python health configuration
    @GetMapping("/api/health")
    @ResponseBody
    public Map<String, String> health() {
        return Map.of(
                "java", "running",
                "python", "configured at http://127.0.0.1:8000"
        );
    }
}
