package com.krdx.catalogo.domain.port.in;

import java.util.List;

import com.krdx.catalogo.application.dto.TallaResponse;

public interface ListarTallasActivasUseCase {
    List<TallaResponse> listar();
}
