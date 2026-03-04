package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ActualizarTallaCommand;
import com.krdx.catalogo.application.dto.TallaResponse;

import java.util.UUID;

public interface ActualizarTallaUseCase {
    TallaResponse actualizar(UUID id, ActualizarTallaCommand cmd);
}
