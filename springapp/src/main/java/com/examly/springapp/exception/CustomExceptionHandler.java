package com.examly.springapp.exception;

public class CustomExceptionHandler extends RuntimeException {

    public CustomExceptionHandler(String msg)
    {
        super(msg);
    }
}
