package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.Producto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductoResponse(
        UUID id,
        UUID idCategoria,
        String nombre,
        String descripcion,
        String emojiIcono,
        BigDecimal precioVentaEstandar,
        boolean activo) {
    public static ProductoResponse from(Producto p) {
        return new ProductoResponse(
                p.getId(), p.getIdCategoria(), p.getNombre(), p.getDescripcion(),
                p.getEmojiIcono(), p.getPrecioVentaEstandar(), p.isActivo());
    }
}
