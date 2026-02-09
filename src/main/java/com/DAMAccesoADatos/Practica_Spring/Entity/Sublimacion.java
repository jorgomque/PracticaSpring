package com.DAMAccesoADatos.Practica_Spring.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

@Entity
public class Sublimacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Setter
    @Column
    @NotNull
    private String nombre;

    @Column
    @NotNull
    //@Pattern()
    private String combinacion;

    @Column
    @Min(value = 2)
    @Max(value = 6)
    @NotNull
    private int nivelMaximo;

    @Column
    @NotNull
    private String efecto;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Categoria categoria;

    public Sublimacion() {
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCombinacion() {
        return combinacion;
    }

    public void setCombinacion(String combinacion) {
        this.combinacion = combinacion;
    }

    public int getNivelMaximo() {
        return nivelMaximo;
    }

    public void setNivelMaximo(int nivelMaximo) {
        this.nivelMaximo = nivelMaximo;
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
