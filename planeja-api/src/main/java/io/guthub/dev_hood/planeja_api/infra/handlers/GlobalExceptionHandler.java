package io.guthub.dev_hood.planeja_api.infra.handlers;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.guthub.dev_hood.planeja_api.common.exceptions.ValidationException;
import io.guthub.dev_hood.planeja_api.common.validation.CampoInvalido;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException e){
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var body = Map.of(
        "timestamp", LocalDateTime.now(), 
        "status", status.value(),
        "error", e.getMessage(),
    "camposInvalidos", e.getCamposInvalidos());

    return ResponseEntity.status(status).body(body);

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        var camposInvalidos = e.getFieldErrors().stream().map(fieldError-> new CampoInvalido(fieldError.getField(), fieldError.getDefaultMessage())).toList();
        var status = HttpStatus.UNPROCESSABLE_CONTENT;
        var body = Map.of(
        "timestamp", LocalDateTime.now(), 
        "status", status.value(),
        "error", e.getLocalizedMessage(),
    "camposInvalidos", camposInvalidos);

    return ResponseEntity.status(status).body(body);

    }
}
