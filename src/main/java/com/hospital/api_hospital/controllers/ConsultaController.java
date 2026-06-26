package com.hospital.api_hospital.controllers;

import com.hospital.api_hospital.models.Consulta;
import com.hospital.api_hospital.services.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {
    @Autowired
    private ConsultaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consulta cadastrar(@RequestBody Consulta consulta) { return service.cadastrar(consulta); }
}
