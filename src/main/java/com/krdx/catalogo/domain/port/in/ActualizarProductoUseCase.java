package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ActualizarProductoCommand;
import com.krdx.catalogo.application.dto.ProductoResponse;

import java.util.UUID;

public interface ActualizarProductoUseCase {
    ProductoResponse actualizar(UUID id, ActualizarProductoCommand cmd);
}
