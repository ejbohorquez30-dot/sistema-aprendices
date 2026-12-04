package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.service.AprendizService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/aprendices")
@Tag(name = "Aprendices")
public class AprendizController {

    private final AprendizService servicio;

    public AprendizController(AprendizService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar aprendizs")
    public List<AprendizResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar aprendiz por id")
    public AprendizResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Registrar aprendiz")
    public ResponseEntity<AprendizResponse> crear(@Valid @RequestBody AprendizRequest solicitud) {
        AprendizResponse creado = servicio.crear(solicitud);
        return ResponseEntity.created(URI.create("/api/aprendices/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar aprendiz")
    public AprendizResponse actualizar(@PathVariable Long id, @Valid @RequestBody AprendizRequest solicitud) {
        return servicio.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar aprendiz")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ficha/{fichaId}")
    @Operation(summary = "Consultar aprendices por ficha")
    public List<AprendizResponse> porFicha(@PathVariable Long fichaId) {
        return servicio.listarPorFicha(fichaId);
    }
}
