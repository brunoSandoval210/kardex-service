package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ActualizarCategoriaCommand;
import com.krdx.catalogo.application.dto.CategoriaResponse;

import java.util.UUID;

public interface ActualizarCategoriaUseCase {
    CategoriaResponse actualizar(UUID id, ActualizarCategoriaCommand cmd);
}
