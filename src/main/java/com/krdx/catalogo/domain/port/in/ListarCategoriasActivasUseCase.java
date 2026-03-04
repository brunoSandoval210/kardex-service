package com.krdx.catalogo.domain.port.in;

import java.util.List;

import com.krdx.catalogo.application.dto.CategoriaResponse;

public interface ListarCategoriasActivasUseCase {
    List<CategoriaResponse> listar();
}
