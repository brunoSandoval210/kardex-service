package com.krdx.catalogo.application.dto;

import jakarta.validation.constraints.NotBlank;

public record CrearCategoriaCommand(
        @NotBlank String nombre,
        String descripcion) {
}
