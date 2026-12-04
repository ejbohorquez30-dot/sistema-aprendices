package com.sena.sistemaaprendices.dto;

/** Elemento simple de catálogo (tipos de documento, programas) para llenar listas desplegables. */
public record CatalogoResponse(Long id, String codigo, String nombre) {
}
