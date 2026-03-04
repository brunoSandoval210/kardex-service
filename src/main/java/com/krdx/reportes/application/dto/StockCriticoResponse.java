package com.krdx.reportes.application.dto;

import java.util.UUID;

public record StockCriticoResponse(
    UUID idVariante,
    String sku,
    UUID idProducto,
    String nombreProducto,
    String emojiIcono,
    int stockDisponible,
    int stockMinimo,
    int deficit
) {}
