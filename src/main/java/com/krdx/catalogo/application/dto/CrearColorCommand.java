package com.krdx.catalogo.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CrearColorCommand(
        @NotBlank String nombre,
        @NotBlank @Pattern(regexp = "^#([0-9A-Fa-f]{6})$", message = "Formato hex inválido (ej: #1A237E)") String hexCode) {
}
