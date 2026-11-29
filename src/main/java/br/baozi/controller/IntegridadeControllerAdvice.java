package br.baozi.controller;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class IntegridadeControllerAdvice {
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail conflito() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "A operação viola um vínculo entre registros.");
    }
}
