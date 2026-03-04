package com.krdx.inventario.domain.port.out;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto que inventario declara para consultar información de productos del
 * módulo catalogo.
 * Solo expone lo que inventario necesita — no el modelo completo de catalogo.
 */
public interface ObtenerProductoPort {
    Optional<ProductoInfo> findById(UUID id);

    record ProductoInfo(UUID id, String nombre, java.math.BigDecimal precioVentaEstandar) {
    }
}
