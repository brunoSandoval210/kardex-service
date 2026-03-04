package com.krdx.ecommerce.domain.port.in;

import com.krdx.ecommerce.application.dto.StockPublicoResponse;

import java.util.List;
import java.util.UUID;

public interface ConsultarStockPublicoUseCase {
    List<StockPublicoResponse> consultar(UUID idProducto);
}
