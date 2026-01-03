package com.utfpr.posjavabanco.repository;

import com.utfpr.posjavabanco.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    List<Funcionario> findByNomeAndDependentes(String nome, int dependentes);

    @Query("SELECT f FROM Funcionario f WHERE f.departamento.id = :idDepartamento")
    List<Funcionario> findPorDepartamento(@Param("idDepartamento") Long idDepartamento);

    @Query("SELECT f FROM Funcionario f WHERE f.salario = (SELECT MAX(f2.salario) FROM Funcionario f2)")
    Optional<Funcionario> findFuncionarioComMaiorSalario();

    List<Funcionario> findTop3ByOrderBySalarioDesc();

    @Query("SELECT f FROM Funcionario f WHERE f.dependentes = 0 ORDER BY f.nome ASC")
    List<Funcionario> findSemDependentesOrdenado();

    @Query("SELECT f FROM Funcionario f WHERE f.salario > :salario")
    List<Funcionario> findBySalarioMaiorQue(@Param("salario") double salario);

    @Query(value = "SELECT * FROM funcionario WHERE salario > :salario", nativeQuery = true)
    List<Funcionario> findBySalarioMaiorQueNativo(@Param("salario") double salario);

    List<Funcionario> findPorDependentes(@Param("dependentes") int dependentes);

    List<Funcionario> findPorParteDoNome(@Param("nome") String nome);
}
