package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.StockResponse;

import java.util.UUID;

public interface ConsultarStockUseCase {
    StockResponse consultar(UUID idVariante);
}
