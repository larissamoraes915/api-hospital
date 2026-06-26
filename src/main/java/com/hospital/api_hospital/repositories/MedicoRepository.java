package com.hospital.api_hospital.repositories;

import com.hospital.api_hospital.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {
    
    @Query("SELECT m FROM Medico m LEFT JOIN Consulta c ON c.medico.id = m.id GROUP BY m.id ORDER BY COUNT(c.id) DESC")
    List<Medico> findMedicosComMaisConsultas();
}