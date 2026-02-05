package com.DAMAccesoADatos.Practica_Spring.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class Sublimacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String nombre;

    @Column
    @Min(value = 2)
    @Max(value = 6)
    private int nivelMaxio;

    @Column
    private String efecto;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;

    public Sublimacion() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivelMaxio() {
        return nivelMaxio;
    }

    public void setNivelMaxio(int nivelMaxio) {
        this.nivelMaxio = nivelMaxio;
    }

    public String getEfecto() {
        return efecto;
    }

    public void setEfecto(String efecto) {
        this.efecto = efecto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
