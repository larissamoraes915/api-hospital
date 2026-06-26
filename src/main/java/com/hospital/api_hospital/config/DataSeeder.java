package com.hospital.api_hospital.config;

import com.hospital.api_hospital.models.Medico;
import com.hospital.api_hospital.models.Paciente;
import com.hospital.api_hospital.repositories.MedicoRepository;
import com.hospital.api_hospital.repositories.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Arrays;

@Configuration
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public void run(String... args) throws Exception {
        if (medicoRepository.count() == 0 && pacienteRepository.count() == 0) {

            Medico m1 = new Medico(null, "Dr. Carlos Eduardo", "12345-SP", "Cardiologista");
            Medico m2 = new Medico(null, "Dra. Ana Clara", "54321-RJ", "Ortopedista");

            Paciente p1 = new Paciente(null, "João Silva", "111.111.111-11", LocalDate.of(1980, 5, 15), "11999999999");
            Paciente p2 = new Paciente(null, "Maria Oliveira", "222.222.222-22", LocalDate.of(1992, 8, 20), "21988888888");

            medicoRepository.saveAll(Arrays.asList(m1, m2));
            pacienteRepository.saveAll(Arrays.asList(p1, p2));

            System.out.println("✅ Médicos e Pacientes iniciais inseridos com sucesso no PostgreSQL!");
        }
    }
}