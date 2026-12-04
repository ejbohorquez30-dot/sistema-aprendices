package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.DashboardEvaluaciones;
import com.sena.sistemaaprendices.dto.DashboardResumen;
import com.sena.sistemaaprendices.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard")
public class DashboardController {

    private final DashboardService servicio;

    public DashboardController(DashboardService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/resumen")
    @Operation(summary = "Indicadores generales calculados desde la base de datos")
    public DashboardResumen resumen() {
        return servicio.resumen();
    }

    @GetMapping("/evaluaciones")
    @Operation(summary = "Resumen de resultados de evaluación")
    public DashboardEvaluaciones evaluaciones() {
        return servicio.evaluaciones();
    }
}
