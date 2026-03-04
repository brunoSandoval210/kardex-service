package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ProductoFiltros;
import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.shared.dto.PageResponse;

public interface ListarProductosUseCase {
    PageResponse<ProductoResponse> listar(ProductoFiltros filtros, int page, int size, String sort, String dir);
}
