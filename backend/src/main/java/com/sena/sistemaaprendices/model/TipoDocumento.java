package com.sena.sistemaaprendices.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tipos_documento")
public class TipoDocumento {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_documento")
    private Long id;

    @Column(name = "sigla")
    private String sigla;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "estado")
    private String estado;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
