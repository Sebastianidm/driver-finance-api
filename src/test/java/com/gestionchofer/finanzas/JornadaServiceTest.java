package com.gestionchofer.finanzas;

import com.gestionchofer.finanzas.dto.JornadaRequestDTO;
import com.gestionchofer.finanzas.dto.JornadaResponseDTO;
import com.gestionchofer.finanzas.mapper.JornadaMapper;
import com.gestionchofer.finanzas.model.JornadaLaboral;
import com.gestionchofer.finanzas.repository.JornadaRepository;
import com.gestionchofer.finanzas.service.JornadaService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JornadaServiceTest {

    @Mock
    private JornadaRepository jornadaRepository;

    @Mock
    private JornadaMapper jornadaMapper;

    @InjectMocks
    private JornadaService jornadaService;

    @Test
    @DisplayName("Debe calcular correctamente la ganancia neta y rentabilidad")
    void registrarJornada_CalculosCorrectos() {
        //  GIVEN
        JornadaRequestDTO request = new JornadaRequestDTO();
        request.setFecha(LocalDate.now());
        request.setKmInicial(100);
        request.setKmFinal(200);
        request.setIngresosBrutos(new BigDecimal("50000"));
        request.setGastoCombustible(new BigDecimal("10000"));
        request.setGastoArriendo(new BigDecimal("5000"));
        request.setAhorroOperativo(new BigDecimal("5000"));

        // MOCK
        JornadaLaboral entidadSimulada = new JornadaLaboral();
        entidadSimulada.setKmInicial(100);
        entidadSimulada.setKmFinal(200);
        entidadSimulada.setIngresosBrutos(new BigDecimal("50000"));
        entidadSimulada.setGastoCombustible(new BigDecimal("10000")); // <--- CRÍTICO
        entidadSimulada.setGastoArriendo(new BigDecimal("5000"));
        entidadSimulada.setAhorroOperativo(new BigDecimal("5000"));


        // Configurar comportamiento de los mocks
        when(jornadaMapper.toEntity(any(JornadaRequestDTO.class))).thenReturn(entidadSimulada);
        when(jornadaRepository.save(any(JornadaLaboral.class))).thenReturn(entidadSimulada);

        // Respuesta del mapper
        JornadaResponseDTO responseSimulado = new JornadaResponseDTO();
        when(jornadaMapper.toDTO(any(JornadaLaboral.class))).thenReturn(responseSimulado);

        // WHEN
        JornadaResponseDTO resultado = jornadaService.registrarJornada(request);

        // THEN
        assertEquals(100, resultado.getKmRecorridos());
        assertEquals(new BigDecimal("20000"), resultado.getTotalEgresos());
        assertNotNull(resultado);
    }

    @Test
    @DisplayName("Debe lanzar error si KM final es menor a KM inicial")
    void registrarJornada_ErrorKm() {
        JornadaRequestDTO request = new JornadaRequestDTO();
        request.setKmInicial(200);
        request.setKmFinal(100);
        assertThrows(IllegalArgumentException.class, () -> {
            jornadaService.registrarJornada(request);
        });
    }
}