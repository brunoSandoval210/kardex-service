package com.krdx.proveedores.domain.port.in;

import java.util.List;

import com.krdx.proveedores.application.dto.ProveedorResponse;

public interface ListarProveedoresActivosUseCase {
    List<ProveedorResponse> listar();
}
