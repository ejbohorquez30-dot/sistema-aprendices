package com.sena.sistemaaprendices.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record AprendizRequest(
        @NotBlank(message = "Los nombres son obligatorios") @Size(max = 80, message = "Máximo 80 caracteres") String nombres,
        @NotBlank(message = "Los apellidos son obligatorios") @Size(max = 80, message = "Máximo 80 caracteres") String apellidos,
        @NotBlank(message = "El correo es obligatorio") @Email(message = "El correo no tiene un formato válido") @Size(max = 120) String correo,
        @NotNull(message = "El tipo de documento es obligatorio") Long tipoDocumentoId,
        @NotBlank(message = "El número de documento es obligatorio") @Pattern(regexp = "[A-Za-z0-9]{4,20}", message = "Documento: 4 a 20 letras o números") String numeroDocumento,
        @Pattern(regexp = "^$|[0-9+ ]{7,20}", message = "Teléfono: 7 a 20 dígitos") String telefono,
        @Past(message = "La fecha de nacimiento debe ser una fecha pasada") LocalDate fechaNacimiento,
        @Size(max = 150, message = "Máximo 150 caracteres") String direccion,
        Long fichaId,
        @Pattern(regexp = "ACTIVO|INACTIVO|RETIRADO|EGRESADO", message = "Estado permitido: ACTIVO, INACTIVO, RETIRADO o EGRESADO") String estado) {
}
