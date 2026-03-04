package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ColorResponse;

public interface ListarColoresUseCase {
    com.krdx.shared.dto.PageResponse<ColorResponse> listar(int page, int size, String sort, String dir, String nombre, Boolean activo);
}
