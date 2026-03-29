package com.app.backend_spring.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    
    @Column(name = "portada_url")
    private String portadaUrl;
    
    @Column(name = "paginas_leidas")
    private Integer paginasLeidas;
    
    @Column(name = "paginas_totales")
    private Integer paginasTotales;
    
    @Column(name = "capitulo_actual")
    private String capituloActual;
    
    private String estado;

    // NUEVO CAMPO PARA LA DESCRIPCIÓN
    @Column(columnDefinition = "TEXT") 
    private String sinopsis;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getPortadaUrl() { return portadaUrl; }
    public void setPortadaUrl(String portadaUrl) { this.portadaUrl = portadaUrl; }

    public Integer getPaginasLeidas() { return paginasLeidas; }
    public void setPaginasLeidas(Integer paginasLeidas) { this.paginasLeidas = paginasLeidas; }

    public Integer getPaginasTotales() { return paginasTotales; }
    public void setPaginasTotales(Integer paginasTotales) { this.paginasTotales = paginasTotales; }

    public String getCapituloActual() { return capituloActual; }
    public void setCapituloActual(String capituloActual) { this.capituloActual = capituloActual; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }
}