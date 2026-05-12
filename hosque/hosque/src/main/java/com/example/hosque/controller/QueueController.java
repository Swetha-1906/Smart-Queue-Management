package com.example.hosque.controller;

import com.example.hosque.dto.PatientTriageRequest;
import com.example.hosque.dto.TriageResult;
import com.example.hosque.model.Token;
import com.example.hosque.service.TriageService;
import com.example.hosque.service.TokenService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/queue")
@CrossOrigin(originPatterns = "*")
public class QueueController {

    @Autowired
    private TriageService triageService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private RestTemplate restTemplate; 
    @Value("${notify.service.url}")
    private String notifyServiceUrl;

    @PostMapping("/generate")
    public ResponseEntity<?> generateToken(@RequestBody PatientTriageRequest request) {

        try {

            TriageResult result =
                    triageService.assignPriority(request);

            int tokenNumber =
                    tokenService.generateToken(
                            request,
                            result
                    );

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "tokenNumber", tokenNumber,
                    "priority", result.getPriority(),
                    "message", "Token generated successfully"
            ));

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.status(500).body(
                    Map.of(
                            "success", false,
                            "message", "Server error"
                    )
            );
        }
    }


    @PostMapping("/complete")
    public ResponseEntity<?> completeToken(
            @RequestBody Map<String, Integer> body
    ) {

        int tokenNumber = body.get("tokenNumber");

        tokenService.completeToken(tokenNumber);


        List<Token> pendingTokens =
                tokenService.getPendingTokens();


        restTemplate.postForObject(
                notifyServiceUrl,
                pendingTokens,
                String.class
        );


        return ResponseEntity.ok(
                Map.of("success", true)
        );
    }


    @GetMapping("/pending")
    public ResponseEntity<?> pendingTokens() {

        List<Token> tokens =
                tokenService.getPendingTokens();

        return ResponseEntity.ok(tokens);
    }

    @GetMapping("/history/{patientId}")
    public ResponseEntity<?> patientHistory(@PathVariable Long patientId) {

        List<Token> tokens =
                tokenService.getPatientHistory(patientId);

        return ResponseEntity.ok(tokens);
    }

}
