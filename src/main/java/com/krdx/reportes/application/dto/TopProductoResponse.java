package com.krdx.reportes.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record TopProductoResponse(
    UUID idProducto,
    String nombreProducto,
    String emojiIcono,
    int unidadesVendidas,
    BigDecimal ingresoTotal
) {}
