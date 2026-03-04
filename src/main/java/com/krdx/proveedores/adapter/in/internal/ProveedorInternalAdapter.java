package com.krdx.proveedores.adapter.in.internal;

import com.krdx.inventario.domain.port.out.ObtenerProveedorPort;
import com.krdx.proveedores.domain.port.in.ObtenerProveedorUseCase;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Internal adapter: proveedores exposes Proveedor info to inventario.
 */
@Component
public class ProveedorInternalAdapter implements ObtenerProveedorPort {

    private final ObtenerProveedorUseCase obtenerProveedorUseCase;

    public ProveedorInternalAdapter(ObtenerProveedorUseCase obtenerProveedorUseCase) {
        this.obtenerProveedorUseCase = obtenerProveedorUseCase;
    }

    @Override
    public Optional<ProveedorInfo> findById(UUID id) {
        try {
            var response = obtenerProveedorUseCase.obtener(id);
            return Optional.of(new ProveedorInfo(response.id(), response.razonSocial()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
