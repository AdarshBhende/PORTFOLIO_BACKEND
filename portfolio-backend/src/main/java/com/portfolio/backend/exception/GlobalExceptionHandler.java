package com.portfolio.backend.exception;

import com.portfolio.backend.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// @RestControllerAdvice = a @ControllerAdvice + @ResponseBody. Spring routes
// ANY exception thrown from ANY @RestController straight here, instead of
// each controller needing its own try/catch. One place, consistent JSON.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Fires automatically whenever @Valid fails on a @RequestBody (e.g. a bad
    // ContactRequest) — this is what turns "cannot be empty" into a real
    // field-by-field JSON response instead of Spring's default 400 page.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(error.getField(), error.getDefaultMessage());
        }
        ApiError error = new ApiError(
                LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Validation failed", fieldErrors
        );
        return ResponseEntity.badRequest().body(error);
    }

    // Catch-all safety net: anything unexpected becomes a clean 500 instead
    // of a raw stack trace being sent to the client.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {
        ApiError error = new ApiError(
                LocalDateTime.now(), HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Something went wrong. Please try again.", null
        );
        return ResponseEntity.internalServerError().body(error);
    }
    @ExceptionHandler(java.util.NoSuchElementException.class)
    public ResponseEntity<ApiError> handleNotFound(java.util.NoSuchElementException ex) {
        ApiError error = new ApiError(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}