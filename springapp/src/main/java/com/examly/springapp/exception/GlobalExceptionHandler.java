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
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

// @RestControllerAdvice
// public class GlobalExceptionHandler {

//     @ExceptionHandler(RuntimeException.class)
//     public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
//         return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
//     }

//     @ExceptionHandler(IllegalArgumentException.class)
//     public ResponseEntity<Map<String, String>> handleIllegal(IllegalArgumentException ex) {
//         return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
//     }

   
// }


// @RestControllerAdvice
// public class GlobalExceptionHandler {

//     // Handle only IllegalArgumentException as 400
//     @ExceptionHandler(IllegalArgumentException.class)
//     public ResponseEntity<Map<String, String>> handleIllegal(IllegalArgumentException ex) {
//         return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
//     }

//     // Optional: handle other RuntimeExceptions as 400, but exclude ResponseStatusException
//     @ExceptionHandler(RuntimeException.class)
//     public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
//         if (ex instanceof ResponseStatusException) {
//             throw (ResponseStatusException) ex; // let Spring handle 404
//         }
//         return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
//     }
// }
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegal(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> handleResponseStatus(ResponseStatusException ex) {
        return ResponseEntity.status(ex.getStatusCode())
                             .body(Map.of("message", ex.getReason()));
    }

    // Optional: other RuntimeExceptions
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
        return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
    }
}
