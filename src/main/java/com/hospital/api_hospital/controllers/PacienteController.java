package com.hospital.api_hospital.controllers;

import com.hospital.api_hospital.models.Paciente;
import com.hospital.api_hospital.services.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {
    @Autowired
    private PacienteService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Paciente cadastrar(@RequestBody Paciente paciente) { return service.cadastrar(paciente); }

    @GetMapping
    public List<Paciente> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public Paciente buscarPorId(@PathVariable Long id) { return service.buscarPorId(id); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) { service.remover(id); }
}
