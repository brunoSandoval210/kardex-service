package com.krdx.proveedores.domain.port.in;

import com.krdx.proveedores.application.dto.ProveedorResponse;

import java.util.UUID;

public interface ObtenerProveedorUseCase {
    ProveedorResponse obtener(UUID id);
}
