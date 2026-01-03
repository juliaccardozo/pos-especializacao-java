package com.utfpr.posjavabanco.repository;

import com.utfpr.posjavabanco.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
}