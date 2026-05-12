package com.example.hosque.dto;

public class TriageResult {
    private String priority; 
    private String reason;

    public TriageResult() {}

    public TriageResult(String priority, String reason) {
        this.priority = priority;
        this.reason = reason;
    }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}