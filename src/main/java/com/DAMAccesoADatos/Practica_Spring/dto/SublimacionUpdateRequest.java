package com.DAMAccesoADatos.Practica_Spring.dto;

import com.DAMAccesoADatos.Practica_Spring.Entity.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SublimacionUpdateRequest {
    @NotNull
    private String efecto;

}
