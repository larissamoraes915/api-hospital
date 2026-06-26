package com.hospital.api_hospital.controllers;

import com.hospital.api_hospital.models.Medico;
import com.hospital.api_hospital.services.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {
    @Autowired
    private MedicoService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medico cadastrar(@RequestBody Medico medico) { return service.cadastrar(medico); }

    @GetMapping
    public List<Medico> listar() { return service.listar(); }

    @GetMapping("/ranking")
    public List<Medico> ranking() { return service.rankingConsultas(); }
}
