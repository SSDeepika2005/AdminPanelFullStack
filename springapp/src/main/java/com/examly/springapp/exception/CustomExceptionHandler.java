package com.examly.springapp.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@ResponseStatus(HttpStatus.NOT_FOUND)
public class CustomExceptionHandler extends RuntimeException {

    // public CustomExceptionHandler(String msg)
    // {
    //     super(msg);
    // }

    // @ResponseStatus(HttpStatus.NOT_FOUND)
// public class CustomExceptionHandler extends RuntimeException {
    public CustomExceptionHandler(Long id) {
        super("Product not found: " + id);
    }
}

// }
