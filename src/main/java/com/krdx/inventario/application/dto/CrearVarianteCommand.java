package com.krdx.inventario.application.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.UUID;

public record CrearVarianteCommand(
        @NotNull UUID idProducto,
        @NotNull UUID idColor,
        @NotNull UUID idTalla,
        @NotNull UUID idProveedor,
        BigDecimal precioVentaEspecifico,
        @PositiveOrZero int stockMinimo) {
}
