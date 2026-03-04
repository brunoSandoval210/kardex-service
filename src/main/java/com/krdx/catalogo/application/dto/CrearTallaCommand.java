package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.TipoTalla;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CrearTallaCommand(
        @NotBlank String valor,
        @NotNull TipoTalla tipo,
        @Positive int ordenVisual) {
}
