package com.fatec.cadastro.controller.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> manipularIntegridadeDado(DataIntegrityViolationException ex) {
        String erroResposta = "Verifique os dados enviados";
        return new ResponseEntity<>(erroResposta, HttpStatus.BAD_REQUEST);
    }
}
