package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/instructores")
@Tag(name = "Instructores")
public class InstructorController {

    private final InstructorService servicio;

    public InstructorController(InstructorService servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    @Operation(summary = "Listar instructors")
    public List<InstructorResponse> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar instructor por id")
    public InstructorResponse obtener(@PathVariable Long id) {
        return servicio.obtener(id);
    }

    @PostMapping
    @Operation(summary = "Registrar instructor")
    public ResponseEntity<InstructorResponse> crear(@Valid @RequestBody InstructorRequest solicitud) {
        InstructorResponse creado = servicio.crear(solicitud);
        return ResponseEntity.created(URI.create("/api/instructores/" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar instructor")
    public InstructorResponse actualizar(@PathVariable Long id, @Valid @RequestBody InstructorRequest solicitud) {
        return servicio.actualizar(id, solicitud);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar instructor")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/fichas")
    @Operation(summary = "Consultar las fichas asignadas al instructor")
    public List<FichaResponse> fichas(@PathVariable Long id) {
        return servicio.fichasAsignadas(id);
    }
}
