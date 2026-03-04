package com.krdx.inventario.domain.port.in;

import java.time.LocalDate;
import java.util.UUID;

import com.krdx.inventario.application.dto.MovimientoResponse;

public interface ListarMovimientosUseCase {
    com.krdx.shared.dto.PageResponse<MovimientoResponse> listar(UUID idVariante, int page, int size, String tipo, LocalDate fechaInicio, LocalDate fechaFin);
}
