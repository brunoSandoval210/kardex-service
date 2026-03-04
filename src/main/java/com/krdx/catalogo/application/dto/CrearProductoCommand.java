package com.krdx.catalogo.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record CrearProductoCommand(
        @NotNull UUID idCategoria,
        @NotBlank String nombre,
        String descripcion,
        String emojiIcono,
        @NotNull @Positive BigDecimal precioVentaEstandar) {
}
