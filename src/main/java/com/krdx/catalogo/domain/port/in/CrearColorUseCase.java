package com.krdx.catalogo.domain.port.in;

import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.application.dto.CrearColorCommand;

public interface CrearColorUseCase {
    ColorResponse crear(CrearColorCommand cmd);
}
