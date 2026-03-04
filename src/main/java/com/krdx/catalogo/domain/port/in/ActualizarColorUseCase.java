package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ActualizarColorCommand;
import com.krdx.catalogo.application.dto.ColorResponse;

import java.util.UUID;

public interface ActualizarColorUseCase {
    ColorResponse actualizar(UUID id, ActualizarColorCommand cmd);
}
