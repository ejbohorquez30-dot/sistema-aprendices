package com.sena.sistemaaprendices.repository;

import com.sena.sistemaaprendices.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    List<Evaluacion> findByAprendizId(Long aprendizId);
    List<Evaluacion> findByCompetenciaId(Long competenciaId);
    long countByResultado(String resultado);

    @Query("select avg(e.calificacion) from Evaluacion e")
    Double promedioGeneral();
}
