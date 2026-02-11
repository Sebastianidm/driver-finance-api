package com.gestionchofer.finanzas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // 1. Esto convierte la clase en un "Interceptor" global
public class GlobalExceptionHandler {

    // Error  lógica de negocio
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBusinessLogicError(IllegalArgumentException ex) {
        Map<String, String> response = new HashMap<>();
        response.put("error", "Error de Operación");
        response.put("mensaje", ex.getMessage()); // "El kilometraje final debe ser mayor..."

        // Devolvemos 400 BAD REQUEST (Culpa del cliente)
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // Error de validación (@NotNull, @Positive)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        // Extraemos cada campo que falló y su mensaje
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String campo = ((FieldError) error).getField();
            String mensaje = error.getDefaultMessage();
            errors.put(campo, mensaje);
        });

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}