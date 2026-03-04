package com.fatec.cadastro.controller.correntista;

import com.fatec.cadastro.model.Correntista;
import com.fatec.cadastro.service.Cadastrador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Cadastro {

    @Autowired
    private Cadastrador service;

    @PostMapping("/correntista")
    public ResponseEntity<String> cadastrar(@RequestBody Correntista correntista) {
        this.service.cadastrar(correntista);
        return new ResponseEntity<>("Correntista criado com sucesso.", HttpStatus.CREATED);
    }
}
