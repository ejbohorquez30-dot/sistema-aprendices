package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
    boolean existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(Long tipoDocumentoId, String numeroDocumento, Long id);
}
