package com.gestionchofer.finanzas.repository;

import com.gestionchofer.finanzas.model.JornadaLaboral;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JornadaRepository extends JpaRepository<JornadaLaboral, Long> {
    List<JornadaLaboral> findByFechaBetween(LocalDate inicio, LocalDate fin);

}
