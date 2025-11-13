package com.codeWithJamshed.A4_PaymentAPI.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandling {

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<?> resourceNotFound(ResourceNotFoundException ex){
            Map<String,Object> error=new LinkedHashMap<>();
            error.put("TimeStamp", LocalDateTime.now());
            error.put("Message",ex.getMessage());
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
}

