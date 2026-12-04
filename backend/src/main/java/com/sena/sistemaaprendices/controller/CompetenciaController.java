package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.service.CompetenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/competencias")
@Tag(name = "Competencias")
public class CompetenciaController {

    private final CompetenciaService servicio;

    public CompetenciaController(CompetenciaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar competencias")
    public List<CompetenciaResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar competencia por id")
    public CompetenciaResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Registrar competencia")
    public ResponseEntity<CompetenciaResponse> crear(@Valid @RequestBody CompetenciaRequest solicitud) {
        CompetenciaResponse creado = servicio.crear(solicitud);
        return ResponseEntity.created(URI.create("/api/competencias/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar competencia")
    public CompetenciaResponse actualizar(@PathVariable Long id, @Valid @RequestBody CompetenciaRequest solicitud) {
        return servicio.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar competencia")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/fichas")
    @Operation(summary = "Consultar las fichas relacionadas con la competencia")
    public List<FichaResponse> fichas(@PathVariable Long id) {
        return servicio.fichasRelacionadas(id);
    }
}
