package com.hospital.api_hospital.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.hospital.api_hospital.models.Paciente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDate;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class PacienteControllerIT {

    @Autowired private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
    }

    @Test
    void testFluxoCompletoPaciente() throws Exception {
        Paciente p = new Paciente(null, "Integracao Teste", "000.000.000-00", LocalDate.of(1990, 1, 1), "11988887777");
        String json = objectMapper.writeValueAsString(p);

        String response = mockMvc.perform(post("/pacientes").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andReturn().getResponse().getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(get("/pacientes/" + id)).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(id));

        mockMvc.perform(get("/pacientes")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());

        mockMvc.perform(delete("/pacientes/" + id)).andExpect(status().isNoContent());
        mockMvc.perform(get("/pacientes/" + id)).andExpect(status().isNotFound());
    }
}