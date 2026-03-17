package com.ebook.ebookstore.exception;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.HashMap;
import java.util.Map;
/**
 * Global Exception Handler for the E-Book Store application.
 * This class intercept exceptions thrown by controllers across the entire application
 * and returns specialized, formatted HTTP responses to the client.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	  /**
     * Handles validation errors that occur when request bodies fail JSR-303 constraints.
     * Extracts field-specific error messages (e.g., from @NotBlank or @Min) and 
     * returns them in a key-value pair format.
     * * @param ex The {@link MethodArgumentNotValidException} thrown by Spring Validation.
     * @return A {@link ResponseEntity} containing a map of field names and their error messages 
     * with a {@code 400 Bad Request} status.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
    /**
     * Handles custom {@link ResourceNotFoundException} which is typically thrown 
     * when an entity (like User or Book) does not exist in the database.
     * * @param ex The custom exception containing the error message.
     * @return A {@link ResponseEntity} containing the error details with a 
     * {@code 404 Not Found} status.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleResourceNotFound(ResourceNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("message", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}