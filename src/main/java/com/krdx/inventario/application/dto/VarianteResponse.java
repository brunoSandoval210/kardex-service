package com.krdx.inventario.application.dto;

import com.krdx.inventario.domain.model.Variante;

import java.math.BigDecimal;
import java.util.UUID;

public record VarianteResponse(
        UUID id,
        String sku,
        UUID idProducto,
        UUID idColor,
        UUID idTalla,
        UUID idProveedor,
        BigDecimal costoCpp,
        BigDecimal precioEfectivo,
        int stockDisponible,
        int stockCuarentena,
        int stockReservado,
        int stockMinimo,
        boolean activo) {
    public static VarianteResponse from(Variante v, BigDecimal precioEstandarProducto) {
        return new VarianteResponse(
                v.getId(), v.getSku(), v.getIdProducto(), v.getIdColor(), v.getIdTalla(), v.getIdProveedor(),
                v.getCostoCpp(), v.obtenerPrecioEfectivo(precioEstandarProducto),
                v.getStockDisponible(), v.getStockCuarentena(), v.getStockReservado(),
                v.getStockMinimo(), v.isActivo());
    }
}
