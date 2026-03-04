package com.krdx.inventario.application.dto;

import java.math.BigDecimal;

public record ActualizarVarianteCommand(
        BigDecimal precioVentaEspecifico,
        int stockMinimo) {
}
