package com.gestionchofer.finanzas.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class JornadaResponseDTO {
    private Long id;
    private LocalDate fecha;
    private Integer kmRecorridos;
    private Integer totalViajes;
    private BigDecimal gananciaNeta;
    private BigDecimal rentabilidadPorKm;
    private BigDecimal ingresosBrutos;
    private BigDecimal totalEgresos;
}
