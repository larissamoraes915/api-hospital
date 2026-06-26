package com.hospital.api_hospital.services;

import com.hospital.api_hospital.models.Paciente;
import com.hospital.api_hospital.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class PacienteService {
    @Autowired
    private PacienteRepository repository;

    public Paciente cadastrar(Paciente paciente) { return repository.save(paciente); }
    public List<Paciente> listar() { return repository.findAll(); }
    
    public Paciente buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> 
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Paciente não encontrado"));
    }
    
    public void remover(Long id) {
        Paciente p = buscarPorId(id);
        repository.delete(p);
    }
}
