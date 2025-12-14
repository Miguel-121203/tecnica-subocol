package com.example.PruebaSubocol.infrastructure.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<?> handleApiException(ApiException e) {
        log.error("API Error: {} - {}", e.getErrorCode().getCode(), e.getDetails());

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("code", e.getErrorCode().getCode());
        body.put("message", e.getErrorCode().getMessage());
        body.put("details", e.getDetails());
        body.put("status", e.getErrorCode().getStatus().value());

        return ResponseEntity.status(e.getErrorCode().getStatus()).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGenericException(Exception e) {
        log.error("Unexpected error", e);

        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("code", "ERR001");
        body.put("message", "Internal server error");
        body.put("details", e.getMessage());
        body.put("status", 500);

        return ResponseEntity.status(500).body(body);
    }
}