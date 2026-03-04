package com.krdx.ecommerce.domain.port.out;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface StockAgregadoRepositoryPort {

    /**
     * Retorna stock público agrupado por producto+color+talla (SUM),
     * sin exponer id_proveedor.
     */
    List<StockAgregadoProjection> findStockPublicoPorProducto(UUID idProducto);

    record StockAgregadoProjection(
            UUID idProducto,
            UUID idColor,
            UUID idTalla,
            int stockTotal,
            BigDecimal precioEfectivo) {
    }
}
