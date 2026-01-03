package com.utfpr.posjavabanco.service;

import com.utfpr.posjavabanco.entity.Funcionario;
import com.utfpr.posjavabanco.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {
    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public Optional<Funcionario> buscarPorNomeEQuantidadeDependentes(String nome, int qtd) {
        return funcionarioRepository.findByNomeAndDependentes(nome, qtd).stream().findFirst();
    }

    public List<Funcionario> buscarPorDepartamento(Long idDepartamento) {
        return funcionarioRepository.findPorDepartamento(idDepartamento);
    }

    public Optional<Funcionario> buscarMaiorSalario() {
        return funcionarioRepository.findFuncionarioComMaiorSalario();
    }

    public List<Funcionario> buscarTop3Salarios() {
        return funcionarioRepository.findTop3ByOrderBySalarioDesc();
    }

    public List<Funcionario> buscarSemDependentesOrdenado() {
        return funcionarioRepository.findSemDependentesOrdenado();
    }

    public List<Funcionario> buscarSalarioMaiorQue(double valor) {
        return funcionarioRepository.findBySalarioMaiorQue(valor);
    }

    public List<Funcionario> buscarSalarioMaiorQueNativo(double valor) {
        return funcionarioRepository.findBySalarioMaiorQueNativo(valor);
    }

    public List<Funcionario> buscarPorDependentes(int qtd) {
        return funcionarioRepository.findPorDependentes(qtd);
    }

    public List<Funcionario> buscarPorParteDoNome(String nome) {
        return funcionarioRepository.findPorParteDoNome(nome);
    }
}
