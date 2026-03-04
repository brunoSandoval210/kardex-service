package com.krdx.catalogo.domain.port.in;

import java.util.List;

import com.krdx.catalogo.application.dto.ColorResponse;

public interface ListarColoresActivosUseCase {
    List<ColorResponse> listar();
}
