package com.DAMAccesoADatos.Practica_Spring.dto;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SublimacionCreateRequest {

    @NotBlank
    private String nombre;


    @NotBlank
    private String combinacion;

    @Min(2)
    @Max(6)
    private int nivelMaximo;

    @NotNull
    private Categoria categoria;

    @NotBlank
    @Size(min = 5, max = 250)
    private String efecto;
}
