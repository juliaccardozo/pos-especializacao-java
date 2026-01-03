package com.utfpr.posjavabanco.entity;

import jakarta.persistence.*;
import lombok.Data;

@NamedQuery(
        name = "Funcionario.findPorDependentes",
        query = "SELECT f FROM Funcionario f WHERE f.dependentes = :dependentes"
)
@NamedNativeQuery(
        name = "Funcionario.findPorParteDoNome",
        query = "SELECT * FROM funcionario WHERE nome_funcionario LIKE CONCAT('%', :nome, '%')",
        resultClass = Funcionario.class
)
@Entity
@Table(name = "funcionario")
@Data
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_funcionario", nullable = false)
    private Long id;

    @Column(name = "nome_funcionario", length = 100, nullable = false)
    private String nome;

    @Column(name = "cargo", length = 50, nullable = false)
    private String cargo;

    @Column(name = "salario")
    private Double salario;

    @Column(name = "dependentes")
    private Integer dependentes;

    @ManyToOne
    @JoinColumn(name = "id_departamento", nullable = false)
    private Departamento departamento;
}
