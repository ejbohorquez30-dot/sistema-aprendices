package com.sena.sistemaaprendices.dto;

import jakarta.validation.constraints.*;

public record CompetenciaRequest(
        @NotBlank(message = "El código es obligatorio") @Size(max = 20, message = "Máximo 20 caracteres") String codigo,
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 200, message = "Máximo 200 caracteres") String nombre,
        @Size(max = 2000, message = "Máximo 2000 caracteres") String descripcion,
        @NotNull(message = "La duración en horas es obligatoria") @Min(value = 1, message = "Debe ser mayor a 0") @Max(value = 32000, message = "Valor demasiado alto") Integer duracionHoras,
        @Pattern(regexp = "TECNICA|TRANSVERSAL", message = "Tipo permitido: TECNICA o TRANSVERSAL") String tipo,
        @Pattern(regexp = "ACTIVO|INACTIVO", message = "Estado permitido: ACTIVO o INACTIVO") String estado) {
}
