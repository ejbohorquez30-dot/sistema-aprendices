package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Competencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompetenciaRepository extends JpaRepository<Competencia, Long> {
    boolean existsByCodigoAndIdNot(String codigo, Long id);
}
