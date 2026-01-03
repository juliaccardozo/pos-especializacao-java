package com.utfpr.posjavabanco.repository;

import com.utfpr.posjavabanco.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {

    @Query("SELECT d FROM Departamento d ORDER BY d.id ASC")
    List<Departamento> buscarPrimeiroDepartamento();

}