package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.ActualizarVarianteCommand;
import com.krdx.inventario.application.dto.VarianteResponse;

import java.util.UUID;

public interface ActualizarVarianteUseCase {
    VarianteResponse actualizar(UUID id, ActualizarVarianteCommand cmd);
}
