package com.sena.sistemaaprendices.dto;

public record UsuarioResponse(Long id, String nombres, String apellidos, String correo, Long tipoDocumentoId,
                              String tipoDocumentoSigla, String numeroDocumento, String telefono, String estado) {
}
