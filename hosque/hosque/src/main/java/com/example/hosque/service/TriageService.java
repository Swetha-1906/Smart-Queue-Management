package com.example.hosque.service;

import com.example.hosque.dto.PatientTriageRequest;
import com.example.hosque.dto.TriageResult;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class TriageService {

    public TriageResult assignPriority(PatientTriageRequest req) {
        int age = req.getAge();
        List<String> symptoms = req.getSymptoms() != null ? req.getSymptoms() : Collections.emptyList();

        String priority;
        String reason;

        if (age >= 65 || age <= 12) {
            priority = "CRITICAL";
            reason = "Age requires critical priority";
        } else if (symptoms.contains("Chest Pain") || symptoms.contains("Breathing Difficulty") || symptoms.contains("Unconscious")) {
            priority = "CRITICAL";
            reason = "Critical symptoms detected";
        } else if (symptoms.contains("Fever") || symptoms.contains("Bleeding")) {
            priority = "HIGH";
            reason = "Serious symptoms detected";
        } else {
            priority = "NORMAL";
            reason = "No urgent symptoms";
        }

        return new TriageResult(priority, reason);
    }
}
