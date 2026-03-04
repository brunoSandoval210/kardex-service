package com.krdx.proveedores.domain.port.in;

import com.krdx.proveedores.application.dto.ProveedorResponse;

public interface ListarProveedoresUseCase {
    com.krdx.shared.dto.PageResponse<ProveedorResponse> listar(int page, int size, String sort, String dir, String razonSocial, String rucNif, Boolean activo);
}
