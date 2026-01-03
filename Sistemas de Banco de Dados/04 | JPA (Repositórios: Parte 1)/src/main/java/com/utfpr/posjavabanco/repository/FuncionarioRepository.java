package com.utfpr.posjavabanco.repository;

import com.utfpr.posjavabanco.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
