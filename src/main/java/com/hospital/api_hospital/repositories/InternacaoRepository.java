package com.hospital.api_hospital.repositories;

import com.hospital.api_hospital.models.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
}