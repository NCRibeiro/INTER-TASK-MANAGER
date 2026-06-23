package com.inter.taskmanager.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            MethodArgumentNotValidException.class
    )

    @ResponseStatus(HttpStatus.BAD_REQUEST)

    public Map<String, String>
    handleValidation(
            MethodArgumentNotValidException ex
    ) {

        return Map.of(
                "error",
                "Invalid request"
        );

    }

}