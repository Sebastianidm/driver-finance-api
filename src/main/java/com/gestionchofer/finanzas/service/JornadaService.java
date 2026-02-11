package com.gestionchofer.finanzas.service;

import com.gestionchofer.finanzas.dto.JornadaRequestDTO;
import com.gestionchofer.finanzas.dto.JornadaResponseDTO;
import com.gestionchofer.finanzas.mapper.JornadaMapper;
import com.gestionchofer.finanzas.model.JornadaLaboral;
import com.gestionchofer.finanzas.repository.JornadaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // El de Spring

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JornadaService {

    private final JornadaRepository jornadaRepository;
    private final JornadaMapper jornadaMapper;

    @Transactional
    public JornadaResponseDTO registrarJornada(JornadaRequestDTO request) {
        // Validaciones
        if (request.getKmFinal() <= request.getKmInicial()){
            throw new IllegalArgumentException("El kilometraje final debe ser mayor al inicial.");
        }

        // Preparar datos
        BigDecimal arriendo = Optional.ofNullable(request.getGastoArriendo()).orElse(BigDecimal.ZERO);
        BigDecimal ahorro = Optional.ofNullable(request.getAhorroOperativo()).orElse(BigDecimal.ZERO);

        // Cálculos
        JornadaLaboral entidad = jornadaMapper.toEntity(request);
        int kmRecorridos = request.getKmFinal() - request.getKmInicial();

        BigDecimal totalEgresos = request.getGastoCombustible().add(arriendo).add(ahorro);
        BigDecimal gananciaNeta = request.getIngresosBrutos().subtract(totalEgresos);

        BigDecimal rentabilidadPorKm = BigDecimal.ZERO;
        if (kmRecorridos > 0){
            rentabilidadPorKm = gananciaNeta.divide(
                    new BigDecimal(kmRecorridos),
                    2,
                    RoundingMode.HALF_UP
            );
        }

        entidad.setGastoArriendo(arriendo);
        entidad.setAhorroOperativo(ahorro);
        entidad.setGananciaNeta(gananciaNeta);
        entidad.setRentabilidadPorKm(rentabilidadPorKm);

        JornadaLaboral jornadaGuardada = jornadaRepository.save(entidad);


        return mapToResponseDTO(jornadaGuardada);
    }

    @Transactional(readOnly = true)
    public List<JornadaResponseDTO> obtenerTodas() {
        return jornadaRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<JornadaResponseDTO> filtrarPorFechas(LocalDate inicio, LocalDate fin) {
        return jornadaRepository.findByFechaBetween(inicio, fin).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // Metodo privado que centraliza la lógica de conversión y cálculo de campos volátiles
    private JornadaResponseDTO mapToResponseDTO(JornadaLaboral entidad) {
        JornadaResponseDTO dto = jornadaMapper.toDTO(entidad);

        dto.setKmRecorridos(entidad.getKmFinal() - entidad.getKmInicial());

        BigDecimal totalEgresos = entidad.getGastoCombustible()
                .add(Optional.ofNullable(entidad.getGastoArriendo()).orElse(BigDecimal.ZERO))
                .add(Optional.ofNullable(entidad.getAhorroOperativo()).orElse(BigDecimal.ZERO));

        dto.setTotalEgresos(totalEgresos);

        return dto;
    }
}