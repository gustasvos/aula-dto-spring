package com.fatec.cadastro.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Correntista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;
}
