package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.VarianteFiltros;
import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.shared.dto.PageResponse;

public interface ListarVariantesUseCase {
    PageResponse<VarianteResponse> listar(VarianteFiltros filtros, int page, int size);
}
