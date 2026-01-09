package com.company.platform.ICODIP.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Map<String, Object> handle(RuntimeException ex) {
        return Map.of(
                "error", ex.getMessage(),
                "timestamp", Instant.now()
        );
    }
}
