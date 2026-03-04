package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.application.dto.CrearCategoriaCommand;

public interface CrearCategoriaUseCase {
    CategoriaResponse crear(CrearCategoriaCommand cmd);
}
