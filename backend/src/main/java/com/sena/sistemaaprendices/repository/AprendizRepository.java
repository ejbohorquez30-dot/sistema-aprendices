package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Aprendiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AprendizRepository extends JpaRepository<Aprendiz, Long> {
    List<Aprendiz> findByFichaId(Long fichaId);
    long countByFichaId(Long fichaId);
    long countByEstado(String estado);
    boolean existsByCorreoIgnoreCaseAndIdNot(String correo, Long id);
    boolean existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(Long tipoDocumentoId, String numeroDocumento, Long id);
}
