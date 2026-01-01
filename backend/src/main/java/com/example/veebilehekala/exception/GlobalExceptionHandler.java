package com.example.veebilehekala.exception;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResponse> handleApplication(
            ApplicationException ex) {
        // Use the status code from the exception
        ErrorResponse error = new ErrorResponse(
                ex.getStatusCode(), ex.getMessage(), Instant.now());
        return ResponseEntity.status(ex.getStatusCode()).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(
            Exception ex) {
        // 500 Internal Server Error for unexpected errors
        log.error("Unexpected error", ex);
        ErrorResponse error = new ErrorResponse(
                500, "Internal server error", Instant.now());
        return ResponseEntity.status(500).body(error);
    }

}
