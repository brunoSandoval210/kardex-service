package com.krdx.inventario.application.dto;

import com.krdx.inventario.domain.model.Variante;

import java.math.BigDecimal;
import java.util.UUID;

public record StockResponse(
        UUID idVariante,
        String sku,
        int stockDisponible,
        int stockCuarentena,
        int stockReservado,
        int stockMinimo,
        BigDecimal costoCpp,
        boolean alertaStockMinimo) {
    public static StockResponse from(Variante v) {
        return new StockResponse(
                v.getId(), v.getSku(),
                v.getStockDisponible(), v.getStockCuarentena(), v.getStockReservado(),
                v.getStockMinimo(), v.getCostoCpp(),
                v.getStockDisponible() <= v.getStockMinimo());
    }
}
