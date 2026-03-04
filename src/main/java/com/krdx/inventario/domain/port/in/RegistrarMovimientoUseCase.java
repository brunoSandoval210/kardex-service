package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.RegistrarMovimientoCommand;
import com.krdx.inventario.application.dto.MovimientoResponse;

import java.util.UUID;

public interface RegistrarMovimientoUseCase {
    MovimientoResponse registrar(UUID idVariante, RegistrarMovimientoCommand cmd);
}
