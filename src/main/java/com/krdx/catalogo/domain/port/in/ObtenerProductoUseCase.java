package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ProductoResponse;

import java.util.UUID;

public interface ObtenerProductoUseCase {
    ProductoResponse obtener(UUID id);
}
