package com.krdx.catalogo.adapter.in.internal;

import com.krdx.catalogo.domain.port.in.ObtenerProductoUseCase;
import com.krdx.inventario.domain.port.out.ObtenerProductoPort;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Internal adapter: catalogo exposes Producto info to inventario.
 * Implements the ObtenerProductoPort interface declared by inventario's domain.
 */
@Component
public class ProductoInternalAdapter implements ObtenerProductoPort {

    private final ObtenerProductoUseCase obtenerProductoUseCase;

    public ProductoInternalAdapter(ObtenerProductoUseCase obtenerProductoUseCase) {
        this.obtenerProductoUseCase = obtenerProductoUseCase;
    }

    @Override
    public Optional<ProductoInfo> findById(UUID id) {
        try {
            var response = obtenerProductoUseCase.obtener(id);
            return Optional.of(new ProductoInfo(response.id(), response.nombre(), response.precioVentaEstandar()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
