package com.gestionchofer.finanzas.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class JornadaRequestDTO {

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "El KM inicial es obligatorio")
    @PositiveOrZero(message = "El KM inicial no puede ser negativo")
    private Integer kmInicial;

    @NotNull(message = "El KM final es obligatorio")
    @Positive(message = "El KM final debe ser mayor a 0")
    private Integer kmFinal;

    @NotNull(message = "El total de viajes es obligatorio")
    @PositiveOrZero
    private Integer totalViajes;

    @NotNull(message = "Los ingresos son obligatorios")
    @PositiveOrZero
    private BigDecimal ingresosBrutos;

    @NotNull(message = "El gasto de combustible es obligatorio")
    @PositiveOrZero
    private BigDecimal gastoCombustible;

    @PositiveOrZero
    private BigDecimal gastoArriendo;

    @PositiveOrZero
    private BigDecimal ahorroOperativo;

}
