package com.sena.sistemaaprendices.dto;

import java.time.LocalDate;

public record AprendizResponse(Long id, String nombres, String apellidos, String correo, Long tipoDocumentoId,
                               String tipoDocumentoSigla, String numeroDocumento, String telefono,
                               LocalDate fechaNacimiento, String direccion, Long fichaId, String fichaNumero,
                               String estado) {
}
