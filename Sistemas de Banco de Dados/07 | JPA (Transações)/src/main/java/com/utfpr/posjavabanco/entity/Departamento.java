package com.utfpr.posjavabanco.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "departamento")
@Data
public class Departamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_departamento", nullable = false)
    private Long id;

    @Column(name = "nome_departamento", length = 100, nullable = false)
    private String nome;
}