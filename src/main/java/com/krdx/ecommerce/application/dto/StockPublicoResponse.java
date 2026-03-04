package com.krdx.ecommerce.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record StockPublicoResponse(
        UUID idProducto,
        UUID idColor,
        UUID idTalla,
        int stockTotal,
        BigDecimal precioEfectivo) {
}
