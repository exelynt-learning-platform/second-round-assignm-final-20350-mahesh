package com.EcommerceBackend.ecommerceApp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex) {
        Map<String, Object> errorInfo = new HashMap<>();
        errorInfo.put("timestamp", LocalDateTime.now());
        errorInfo.put("status", HttpStatus.BAD_REQUEST.value());
        errorInfo.put("error", "Bad Request");
        errorInfo.put("message", ex.getMessage());

        return new ResponseEntity<>(errorInfo, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex) {
        Map<String, Object> errorInfo = new HashMap<>();
        errorInfo.put("timestamp", LocalDateTime.now());
        errorInfo.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        errorInfo.put("error", "Internal Server Error");
        errorInfo.put("message", "An unexpected error occurred");

        return new ResponseEntity<>(errorInfo, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
