package com.hospital.api_hospital.services;

import com.hospital.api_hospital.models.Consulta;
import com.hospital.api_hospital.repositories.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsultaService {
    @Autowired
    private ConsultaRepository repository;

    public Consulta cadastrar(Consulta consulta) { return repository.save(consulta); }
}