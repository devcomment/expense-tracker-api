package com.testfile.demo.exception;

import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException e) {

        Map<String, String> fields = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(err -> {
            fields.put(err.getField(), err.getDefaultMessage());
        });

        ErrorResponse body = new ErrorResponse(
                "validation_Error",
                "요청 값이 올바르지 않습니다.",
                fields
        );

        return ResponseEntity.badRequest().body(body);
    }
}
