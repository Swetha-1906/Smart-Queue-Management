package com.example.hosque.dto;

import java.util.List;

public class PatientTriageRequest {
    private Long patientId;
    private String patientName;
    private int age;
    private String complaint;
    private List<String> symptoms;

    private String bp;
    private String spo2;
    private String heartRate;

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getComplaint() { return complaint; }
    public void setComplaint(String complaint) { this.complaint = complaint; }
    public List<String> getSymptoms() { return symptoms; }
    public void setSymptoms(List<String> symptoms) { this.symptoms = symptoms; }
    public String getBp() { return bp; }
    public void setBp(String bp) { this.bp = bp; }
    public String getSpo2() { return spo2; }
    public void setSpo2(String spo2) { this.spo2 = spo2; }
    public String getHeartRate() { return heartRate; }
    public void setHeartRate(String heartRate) { this.heartRate = heartRate; }
}
