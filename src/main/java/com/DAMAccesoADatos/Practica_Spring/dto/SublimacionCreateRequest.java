package com.DAMAccesoADatos.Practica_Spring.dto;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class SublimacionCreateRequest {

    @NotBlank
    private String nombre;


    @NotBlank
    private String combinacion;

    @NotBlank
    private int nivelMaximo;

    @NotNull
    private Categoria categoria;

    @NotBlank
    @Size(min = 50, max = 250)
    private String efecto;
}
