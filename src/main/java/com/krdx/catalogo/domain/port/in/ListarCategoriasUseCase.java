package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.shared.dto.PageResponse;

public interface ListarCategoriasUseCase {
    PageResponse<CategoriaResponse> listar(int page, int size, String sort, String dir, String nombre, Boolean activo);
}
