package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.TallaResponse;

public interface ListarTallasUseCase {
    com.krdx.shared.dto.PageResponse<TallaResponse> listar(int page, int size, String sort, String dir, String tipo, Boolean activo);
}
