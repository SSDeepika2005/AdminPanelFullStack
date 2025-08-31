package com.examly.springapp.exception;
// import org.springframework.http.HttpStatus;
// import org.springframework.web.bind.annotation.ResponseStatus;
// @ResponseStatus(HttpStatus.NOT_FOUND)
// public class CustomExceptionHandler extends RuntimeException {

    // public CustomExceptionHandler(String msg)
    // {
    //     super(msg);
    // }

    // @ResponseStatus(HttpStatus.NOT_FOUND)
// public class CustomExceptionHandler extends RuntimeException {
//     public CustomExceptionHandler(Long id) {
//         super("Product not found: " + id);
//     }
// }

// }


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegal(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }
}

