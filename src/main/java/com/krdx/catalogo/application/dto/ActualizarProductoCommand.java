package com.krdx.catalogo.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ActualizarProductoCommand(
        UUID idCategoria,
        String nombre,
        String descripcion,
        String emojiIcono,
        BigDecimal precioVentaEstandar) {
}
