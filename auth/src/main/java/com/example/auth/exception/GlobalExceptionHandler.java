package com.example.auth.exception;

import com.example.auth.dto.AuthResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<AuthResponse> validationResponse(String message) {
        AuthResponse resp = AuthResponse.builder()
                .success(false)
                .message(message)
                .build();

        return ResponseEntity.badRequest().body(resp);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AuthResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex
    ) {
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(fieldError -> fieldError.getDefaultMessage())
                .orElse("Validation failed");

        return validationResponse(message);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<AuthResponse> handleBindExceptions(BindException ex) {
        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(fieldError -> fieldError.getDefaultMessage())
                .orElse("Validation failed");

        return validationResponse(message);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<AuthResponse> handleConstraintViolationExceptions(
            ConstraintViolationException ex
    ) {
        String message = ex.getConstraintViolations()
                .stream()
                .findFirst()
                .map(violation -> violation.getMessage())
                .orElse("Validation failed");

        return validationResponse(message);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<AuthResponse> handleHandlerMethodValidationException(
            HandlerMethodValidationException ex
    ) {
        String message = ex.getAllErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Validation failed");

        return validationResponse(message);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<AuthResponse> handleAllExceptions(Exception ex) {
        String baseMessage = ex.getMessage() != null ? ex.getMessage() : "Internal server error";

        String devDebug = System.getenv("DEV_DEBUG");
        String finalMessage = baseMessage;
        if (devDebug != null && devDebug.equalsIgnoreCase("true")) {
            java.io.StringWriter sw = new java.io.StringWriter();
            java.io.PrintWriter pw = new java.io.PrintWriter(sw);
            ex.printStackTrace(pw);
            finalMessage = baseMessage + "\n\n" + sw.toString();
        }

        AuthResponse resp = AuthResponse.builder()
                .success(false)
                .message(finalMessage)
                .build();

        return ResponseEntity.status(500).body(resp);
    }
}
