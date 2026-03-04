package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.application.dto.CrearTallaCommand;

public interface CrearTallaUseCase {
    TallaResponse crear(CrearTallaCommand cmd);
}
