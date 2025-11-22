package com.example.veebilehekala.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ErrorResponse> handleApplication(
            ApplicationException ex) {
        // 400 Bad Request for application errors
        ErrorResponse error = new ErrorResponse(
                400, ex.getMessage(), Instant.now());
        return ResponseEntity.badRequest().body(error);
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
