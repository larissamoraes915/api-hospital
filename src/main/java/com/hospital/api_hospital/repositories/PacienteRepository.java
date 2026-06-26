package com.hospital.api_hospital.repositories;

import com.hospital.api_hospital.models.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
