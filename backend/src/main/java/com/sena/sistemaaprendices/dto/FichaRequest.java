package com.sena.sistemaaprendices.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record FichaRequest(
        @NotBlank(message = "El número de ficha es obligatorio") @Pattern(regexp = "[0-9]{4,15}", message = "Número de ficha: 4 a 15 dígitos") String numeroFicha,
        @NotNull(message = "El programa es obligatorio") Long programaId,
        Long instructorLiderId,
        @NotNull(message = "La fecha de inicio es obligatoria") LocalDate fechaInicio,
        @NotNull(message = "La fecha de finalización es obligatoria") LocalDate fechaFin,
        @NotBlank(message = "La jornada es obligatoria") @Pattern(regexp = "MANANA|TARDE|NOCHE|MIXTA", message = "Jornada permitida: MANANA, TARDE, NOCHE o MIXTA") String jornada,
        @Pattern(regexp = "PRESENCIAL|VIRTUAL|A_DISTANCIA", message = "Modalidad permitida: PRESENCIAL, VIRTUAL o A_DISTANCIA") String modalidad,
        @Min(value = 1, message = "El cupo debe ser al menos 1") @Max(value = 200, message = "El cupo máximo es 200") Integer cupoMaximo,
        @Pattern(regexp = "PLANEADA|EN_EJECUCION|FINALIZADA|CANCELADA", message = "Estado permitido: PLANEADA, EN_EJECUCION, FINALIZADA o CANCELADA") String estado) {
}
