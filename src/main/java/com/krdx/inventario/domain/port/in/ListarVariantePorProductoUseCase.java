package com.krdx.inventario.domain.port.in;


import com.krdx.inventario.application.dto.VarianteResponse;

import java.util.List;
import java.util.UUID;

public interface ListarVariantePorProductoUseCase {
    List<VarianteResponse> listar(UUID idProducto);
}
