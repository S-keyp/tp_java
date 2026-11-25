package com.example.tp3.controleurs;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.tp3.exceptions.VilleInsertionException;
import com.example.tp3.exceptions.VilleNotFoundException;

@ControllerAdvice
public class RestResponseEntityExceptionHandler {
    @ExceptionHandler({ VilleInsertionException.class })
    protected ResponseEntity<String> insertError(VilleInsertionException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
    
    @ExceptionHandler({ VilleNotFoundException.class })
    protected ResponseEntity<String> notFoundError(VilleNotFoundException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
