package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FichaRepository extends JpaRepository<Ficha, Long> {
    boolean existsByNumeroFichaAndIdNot(String numeroFicha, Long id);
    List<Ficha> findByInstructorLiderId(Long instructorId);
    List<Ficha> findByCompetenciasId(Long competenciaId);
    long countByEstado(String estado);
}
