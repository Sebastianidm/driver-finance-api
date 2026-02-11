package com.gestionchofer.finanzas.controller;

import com.gestionchofer.finanzas.dto.JornadaRequestDTO;
import com.gestionchofer.finanzas.dto.JornadaResponseDTO;
import com.gestionchofer.finanzas.service.JornadaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/jornadas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class JornadaController {

    private final JornadaService jornadaService;

    @GetMapping
    public ResponseEntity<List<JornadaResponseDTO>> listarJornadas() {
        List<JornadaResponseDTO> historial = jornadaService.obtenerTodas();
        return ResponseEntity.ok(historial);
    }

    @GetMapping("/filtro")
    public ResponseEntity<List<JornadaResponseDTO>> filtrarJornadas(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fin
    ) {
        List<JornadaResponseDTO> filtradas = jornadaService.filtrarPorFechas(inicio, fin);
        return ResponseEntity.ok(filtradas);
    }

    @PostMapping
    public ResponseEntity<JornadaResponseDTO> registrarJornada(@Valid @RequestBody JornadaRequestDTO request) {
        JornadaResponseDTO response = jornadaService.registrarJornada(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}