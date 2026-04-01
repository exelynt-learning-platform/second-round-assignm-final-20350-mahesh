package com.EcommerceBackend.ecommerceApp.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {


		    @ExceptionHandler(ResourceNotFoundException.class)
		    public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
		        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
		    }

		    @ExceptionHandler(MethodArgumentNotValidException.class)
		    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
		        Map<String, String> errors = new HashMap<>();
		        ex.getBindingResult().getFieldErrors()
		                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

		        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
		    }

		    @ExceptionHandler(Exception.class)
		    public ResponseEntity<String> handleGeneral(Exception ex) {
		        return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		    }
}
