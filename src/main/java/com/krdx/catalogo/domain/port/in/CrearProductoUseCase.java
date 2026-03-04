package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.CrearProductoCommand;
import com.krdx.catalogo.application.dto.ProductoResponse;

public interface CrearProductoUseCase {
    ProductoResponse crear(CrearProductoCommand cmd);
}
