package com.sena.sistemaaprendices.dto;

import jakarta.validation.constraints.*;

public record InstructorRequest(
        @NotBlank(message = "Los nombres son obligatorios") @Size(max = 80, message = "Máximo 80 caracteres") String nombres,
        @NotBlank(message = "Los apellidos son obligatorios") @Size(max = 80, message = "Máximo 80 caracteres") String apellidos,
        @NotBlank(message = "El correo es obligatorio") @Email(message = "El correo no tiene un formato válido") @Size(max = 120) String correo,
        @NotNull(message = "El tipo de documento es obligatorio") Long tipoDocumentoId,
        @NotBlank(message = "El número de documento es obligatorio") @Pattern(regexp = "[A-Za-z0-9]{4,20}", message = "Documento: 4 a 20 letras o números") String numeroDocumento,
        @Pattern(regexp = "^$|[0-9+ ]{7,20}", message = "Teléfono: 7 a 20 dígitos") String telefono,
        @NotBlank(message = "La especialidad es obligatoria") @Size(max = 100) String especialidad,
        @Pattern(regexp = "PLANTA|CONTRATISTA", message = "Vinculación permitida: PLANTA o CONTRATISTA") String tipoVinculacion,
        @Pattern(regexp = "ACTIVO|INACTIVO|SUSPENDIDO", message = "Estado permitido: ACTIVO, INACTIVO o SUSPENDIDO") String estado) {
}
