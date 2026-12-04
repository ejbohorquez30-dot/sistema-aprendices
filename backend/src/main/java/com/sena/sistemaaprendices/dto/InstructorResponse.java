package com.sena.sistemaaprendices.dto;

public record InstructorResponse(Long id, String nombres, String apellidos, String correo, Long tipoDocumentoId,
                                 String tipoDocumentoSigla, String numeroDocumento, String telefono,
                                 String especialidad, String tipoVinculacion, String estado) {
}
