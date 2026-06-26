package com.hospital.api_hospital.services;

import com.hospital.api_hospital.models.Paciente;
import com.hospital.api_hospital.repositories.PacienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PacienteServiceTest {

    @Mock
    private PacienteRepository repository;

    @InjectMocks
    private PacienteService service;

    @Test
    void testCadastrarPaciente() {
        Paciente p = new Paciente(null, "Teste", "123", null, "999");
        when(repository.save(any(Paciente.class))).thenReturn(new Paciente(1L, "Teste", "123", null, "999"));
        assertNotNull(service.cadastrar(p).getId());
    }

    @Test
    void testBuscarPorIdExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(new Paciente(1L, "Teste", "123", null, "999")));
        assertEquals(1L, service.buscarPorId(1L).getId());
    }

    @Test
    void testBuscarPorIdNaoExistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.buscarPorId(99L));
    }

    @Test
    void testRemoverPaciente() {
        Paciente p = new Paciente(1L, "Teste", "123", null, "999");
        when(repository.findById(1L)).thenReturn(Optional.of(p));
        doNothing().when(repository).delete(p);
        assertDoesNotThrow(() -> service.remover(1L));
        verify(repository, times(1)).delete(p);
    }
}
