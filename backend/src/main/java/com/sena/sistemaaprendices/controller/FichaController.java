package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.service.AprendizService;
import com.sena.sistemaaprendices.service.FichaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/fichas")
@Tag(name = "Fichas")
public class FichaController {

    private final FichaService servicio;
    private final AprendizService aprendizService;

    public FichaController(FichaService servicio, AprendizService aprendizService) {
        this.servicio = servicio;
        this.aprendizService = aprendizService;
    }

    @GetMapping
    @Operation(summary = "Listar fichas")
    public List<FichaResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar ficha por id")
    public FichaResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Registrar ficha")
    public ResponseEntity<FichaResponse> crear(@Valid @RequestBody FichaRequest solicitud) {
        FichaResponse creado = servicio.crear(solicitud);
        return ResponseEntity.created(URI.create("/api/fichas/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar ficha")
    public FichaResponse actualizar(@PathVariable Long id, @Valid @RequestBody FichaRequest solicitud) {
        return servicio.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar ficha")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/aprendices")
    @Operation(summary = "Consultar los aprendices de una ficha")
    public List<AprendizResponse> aprendices(@PathVariable Long id) {
        return aprendizService.listarPorFicha(id);
    }

    @GetMapping("/{id}/competencias")
    @Operation(summary = "Consultar las competencias de una ficha")
    public List<CompetenciaResponse> competencias(@PathVariable Long id) {
        return servicio.competenciasDeFicha(id);
    }

    @PostMapping("/{id}/competencias/{competenciaId}")
    @Operation(summary = "Asociar una competencia a la ficha")
    public ResponseEntity<List<CompetenciaResponse>> asociar(@PathVariable Long id, @PathVariable Long competenciaId) {
        return ResponseEntity.status(201).body(servicio.asociarCompetencia(id, competenciaId));
    }

    @DeleteMapping("/{id}/competencias/{competenciaId}")
    @Operation(summary = "Quitar una competencia de la ficha")
    public List<CompetenciaResponse> quitar(@PathVariable Long id, @PathVariable Long competenciaId) {
        return servicio.quitarCompetencia(id, competenciaId);
    }
}
