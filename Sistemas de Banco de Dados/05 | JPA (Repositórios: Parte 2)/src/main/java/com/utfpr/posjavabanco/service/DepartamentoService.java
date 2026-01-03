package com.utfpr.posjavabanco.service;

import com.utfpr.posjavabanco.entity.Departamento;
import com.utfpr.posjavabanco.repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoService {
    @Autowired
    private DepartamentoRepository departamentoRepository;

    public Departamento buscarPrimeiroDepartamento() {
        return departamentoRepository.buscarPrimeiroDepartamento().get(0);
    }
}
