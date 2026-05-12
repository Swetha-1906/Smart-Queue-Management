package com.example.hosque.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tokens")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int tokenNumber;
    private Long patientId;
    private String patientName;
    private String priority;
    private String complaint;
    private String symptoms;
    private String bp;
    private String spo2;
    private String heartRate;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    private String status;

    public Token() {}

    public Token(
            int tokenNumber,
            Long patientId,
            String patientName,
            String priority,
            String complaint,
            String symptoms,
            String bp,
            String spo2,
            String heartRate
    ) {
        this.tokenNumber = tokenNumber;
        this.patientId = patientId;
        this.patientName = patientName;
        this.priority = priority;
        this.complaint = complaint;
        this.symptoms = symptoms;
        this.bp = bp;
        this.spo2 = spo2;
        this.heartRate = heartRate;
        this.createdAt = LocalDateTime.now();
        this.status="WAITING";
    }

    // Getters and Setters
    public Long getId() { return id; }
    public int getTokenNumber() { return tokenNumber; }
    public void setTokenNumber(int tokenNumber) { this.tokenNumber = tokenNumber; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getComplaint() { return complaint; }
    public void setComplaint(String complaint) { this.complaint = complaint; }
    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }
    public String getBp() { return bp; }
    public void setBp(String bp) { this.bp = bp; }
    public String getSpo2() { return spo2; }
    public void setSpo2(String spo2) { this.spo2 = spo2; }
    public String getHeartRate() { return heartRate; }
    public void setHeartRate(String heartRate) { this.heartRate = heartRate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    

    public int getPriorityLevel() {
        switch (priority) {
            case "CRITICAL": return 4;
            case "HIGH": return 3;
            case "NORMAL": return 2;
            case "LOW": return 1;
            default: return 0;
        }
    }
}
