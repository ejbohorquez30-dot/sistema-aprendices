package com.sena.sistemaaprendices.model;

import jakarta.persistence.*;

@Entity
@Table(name = "programas_formacion")
public class ProgramaFormacion {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_programa")
    private Long id;

    @Column(name = "codigo_programa")
    private String codigoPrograma;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "nivel")
    private String nivel;

    @Column(name = "duracion_meses")
    private Integer duracionMeses;

    @Column(name = "estado")
    private String estado;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoPrograma() { return codigoPrograma; }
    public void setCodigoPrograma(String codigoPrograma) { this.codigoPrograma = codigoPrograma; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    public Integer getDuracionMeses() { return duracionMeses; }
    public void setDuracionMeses(Integer duracionMeses) { this.duracionMeses = duracionMeses; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
