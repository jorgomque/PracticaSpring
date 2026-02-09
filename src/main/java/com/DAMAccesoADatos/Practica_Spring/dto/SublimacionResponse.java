package com.DAMAccesoADatos.Practica_Spring.dto;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SublimacionResponse {


    private Long id;
    private String nombre;
    private String combinacion;
    private int nivelMaximo;
    private String efecto;
    private Categoria categoria;



}
