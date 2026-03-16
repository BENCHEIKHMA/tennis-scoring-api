package com.example.tennisscoringapi.adapter.input.rest.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class ExceptionAdvice extends ResponseEntityExceptionHandler {

    /**
     * Handles IllegalArgumentException and returns a 400 Bad Request response with the exception message.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleValidationExceptions(IllegalArgumentException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles all other exceptions and returns a 500 Internal Server Error response with a generic error message.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleTechnicalExceptions(Exception ex) {
        return new ResponseEntity<>("Technical error", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
