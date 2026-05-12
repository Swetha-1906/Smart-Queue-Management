package com.example.auth.service;

import com.example.auth.dto.AuthResponse;
import com.example.auth.dto.LoginRequest;
import com.example.auth.dto.RegisterRequest;
import com.example.auth.model.Patient;
import com.example.auth.repository.PatientRepository;
import com.example.auth.util.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;



@Service
public class AuthService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(PatientRepository patientRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil) {
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(RegisterRequest request) {

        if (patientRepository.existsByEmail(request.getEmail())) {
            return AuthResponse.builder()
                    .success(false)
                    .message("Email already registered. Please login instead.")
                    .build();
        }

        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setPassword(passwordEncoder.encode(request.getPassword()));
        patient.setPhone(request.getPhone());
        patient.setAge(request.getAge());
        patient.setRole(Patient.Role.PATIENT);

        patientRepository.save(patient);



        return AuthResponse.builder()
                .success(true)
                .message("Registration successful! Please login.")
                .build();
    }


    public AuthResponse login(LoginRequest request) {

        Patient patient = patientRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (patient == null) {
            return AuthResponse.builder()
                    .success(false)
                    .message("No account found with this email. Please register first.")
                    .build();
        }

        if (!passwordEncoder.matches(
                request.getPassword(),
                patient.getPassword())) {

            return AuthResponse.builder()
                    .success(false)
                    .message("Incorrect password. Please try again.")
                    .build();
        }

        String jwtToken = jwtUtil.generateToken(
                patient.getEmail(),
                patient.getRole().name(),
                patient.getId()
        );

        return AuthResponse.builder()
                .success(true)
                .message("Login successful!")
                .token(jwtToken)
                .patientId(patient.getId())
                .name(patient.getName())
                .role(patient.getRole().name())
                .build();
    }

 
    public boolean validateToken(String token) {
        return jwtUtil.isTokenValid(token);
    }

    public Map<String, Object> getPatientSummary(Long patientId) {
        Patient patient = patientRepository.findById(patientId).orElse(null);

        if (patient == null) {
            return Map.of(
                    "success", false,
                    "message", "Patient not found"
            );
        }

        return Map.of(
                "success", true,
                "patientId", patient.getId(),
                "name", patient.getName()
        );
    }
}
