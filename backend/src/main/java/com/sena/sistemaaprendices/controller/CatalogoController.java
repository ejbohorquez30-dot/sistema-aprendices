package com.sena.sistemaaprendices.controller;

import com.sena.sistemaaprendices.dto.CatalogoResponse;
import com.sena.sistemaaprendices.service.CatalogoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Catálogos")
public class CatalogoController {

    private final CatalogoService servicio;

    public CatalogoController(CatalogoService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/tipos-documento")
    @Operation(summary = "Listar tipos de documento")
    public List<CatalogoResponse> tiposDocumento() {
        return servicio.tiposDocumento();
    }

    @GetMapping("/programas")
    @Operation(summary = "Listar programas de formación")
    public List<CatalogoResponse> programas() {
        return servicio.programas();
    }
}
