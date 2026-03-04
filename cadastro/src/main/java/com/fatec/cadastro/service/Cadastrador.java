package com.fatec.cadastro.service;

import com.fatec.cadastro.model.Correntista;
import com.fatec.cadastro.repository.Correntistas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Cadastrador {

    @Autowired
    private Correntistas repository;

    public void cadastrar(Correntista correntista) {
        this.repository.save(correntista);
    }
}
