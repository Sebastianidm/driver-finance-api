package com.gestionchofer.finanzas.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "jornadas_laborales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JornadaLaboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private Integer kmInicial;
    @Column(nullable = false)
    private Integer kmFinal;
    @Column(nullable = false)
    private Integer totalViajes;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal ingresosBrutos;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal gastoCombustible;

    @Column(precision = 10, scale = 2)
    private BigDecimal gastoArriendo;

    @Column(precision = 10, scale = 2)
    private BigDecimal ahorroOperativo;

    @Column(precision = 10, scale = 2)
    private BigDecimal gananciaNeta;

    @Column(precision = 10, scale = 2)
    private BigDecimal rentabilidadPorKm;

}
