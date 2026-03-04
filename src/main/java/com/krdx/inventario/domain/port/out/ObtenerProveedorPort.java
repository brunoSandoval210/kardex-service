package com.krdx.inventario.domain.port.out;

import java.util.Optional;
import java.util.UUID;

/**
 * Puerto que inventario declara para consultar información de proveedores.
 */
public interface ObtenerProveedorPort {
    Optional<ProveedorInfo> findById(UUID id);

    record ProveedorInfo(UUID id, String razonSocial) {
    }
}
