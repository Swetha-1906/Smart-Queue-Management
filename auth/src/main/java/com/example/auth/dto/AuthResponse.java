package com.example.auth.dto;

public class AuthResponse {

    private String token;
    private String message;
    private boolean success;
    private Long patientId;
    private String name;
    private String role;

    public AuthResponse() {}

    public AuthResponse(String token, String message, boolean success,
                        Long patientId, String name, String role) {
        this.token = token;
        this.message = message;
        this.success = success;
        this.patientId = patientId;
        this.name = name;
        this.role = role;
    }

    // Builder pattern — manual, no Lombok needed
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String token;
        private String message;
        private boolean success;
        private Long patientId;
        private String name;
        private String role;

        public Builder token(String token) { this.token = token; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder success(boolean success) { this.success = success; return this; }
        public Builder patientId(Long patientId) { this.patientId = patientId; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder role(String role) { this.role = role; return this; }

        public AuthResponse build() {
            return new AuthResponse(token, message, success, patientId, name, role);
        }
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}