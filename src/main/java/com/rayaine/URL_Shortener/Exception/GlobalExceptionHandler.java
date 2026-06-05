package com.rayaine.URL_Shortener.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleNotFound(RuntimeException rex){
        Map<String,Object> error = new HashMap<>();
        error.put("error",rex.getMessage());
        error.put("code",404);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
