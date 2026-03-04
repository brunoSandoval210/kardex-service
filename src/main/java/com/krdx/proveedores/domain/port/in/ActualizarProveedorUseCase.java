package com.krdx.proveedores.domain.port.in;

import com.krdx.proveedores.application.dto.ActualizarProveedorCommand;
import com.krdx.proveedores.application.dto.ProveedorResponse;

import java.util.UUID;

public interface ActualizarProveedorUseCase {
    ProveedorResponse actualizar(UUID id, ActualizarProveedorCommand cmd);
}
