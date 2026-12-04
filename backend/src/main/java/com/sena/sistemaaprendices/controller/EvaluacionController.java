package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.service.EvaluacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
@Tag(name = "Evaluaciones")
public class EvaluacionController {

    private final EvaluacionService servicio;

    public EvaluacionController(EvaluacionService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar evaluacións")
    public List<EvaluacionResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar evaluación por id")
    public EvaluacionResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Registrar evaluación")
    public ResponseEntity<EvaluacionResponse> crear(@Valid @RequestBody EvaluacionRequest solicitud) {
        EvaluacionResponse creado = servicio.crear(solicitud);
        return ResponseEntity.created(URI.create("/api/evaluaciones/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar evaluación")
    public EvaluacionResponse actualizar(@PathVariable Long id, @Valid @RequestBody EvaluacionRequest solicitud) {
        return servicio.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar evaluación")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/aprendiz/{aprendizId}")
    @Operation(summary = "Consultar evaluaciones por aprendiz")
    public List<EvaluacionResponse> porAprendiz(@PathVariable Long aprendizId) {
        return servicio.listarPorAprendiz(aprendizId);
    }

    @GetMapping("/competencia/{competenciaId}")
    @Operation(summary = "Consultar evaluaciones por competencia")
    public List<EvaluacionResponse> porCompetencia(@PathVariable Long competenciaId) {
        return servicio.listarPorCompetencia(competenciaId);
    }
}
