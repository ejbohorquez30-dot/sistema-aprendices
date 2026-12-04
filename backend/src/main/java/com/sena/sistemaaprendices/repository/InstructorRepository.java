package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
    boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
    boolean existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(Long tipoDocumentoId, String numeroDocumento, Long id);
}
