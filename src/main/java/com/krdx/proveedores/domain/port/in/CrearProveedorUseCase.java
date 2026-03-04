package com.krdx.proveedores.domain.port.in;

import com.krdx.proveedores.application.dto.CrearProveedorCommand;
import com.krdx.proveedores.application.dto.ProveedorResponse;

public interface CrearProveedorUseCase {
    ProveedorResponse crear(CrearProveedorCommand cmd);
}
