package com.hospital.api_hospital.services;

import com.hospital.api_hospital.models.Medico;
import com.hospital.api_hospital.repositories.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MedicoService {
    @Autowired
    private MedicoRepository repository;

    public Medico cadastrar(Medico medico) { return repository.save(medico); }
    public List<Medico> listar() { return repository.findAll(); }
    public List<Medico> rankingConsultas() { return repository.findMedicosComMaisConsultas(); } // Ex. 9
}
