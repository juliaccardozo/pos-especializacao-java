package com.utfpr.posjavabanco.service;

import com.utfpr.posjavabanco.entity.Departamento;
import com.utfpr.posjavabanco.entity.Funcionario;
import com.utfpr.posjavabanco.repository.DepartamentoRepository;
import com.utfpr.posjavabanco.repository.FuncionarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository departamentoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    public Departamento buscarPrimeiroDepartamento() {
        return departamentoRepository.buscarPrimeiroDepartamento().get(0);
    }

    @Transactional
    public void salvarDepartamento(Departamento departamento) {
        departamentoRepository.save(departamento);

        Funcionario funcionario = new Funcionario();
        funcionario.setNome("Juliana Paes");
        funcionario.setCargo("Recepcionista");
        funcionario.setSalario(15000.0);
        funcionario.setDependentes(5);
        funcionario.setDepartamento(departamento);

        funcionarioRepository.save(funcionario);
    }
}
