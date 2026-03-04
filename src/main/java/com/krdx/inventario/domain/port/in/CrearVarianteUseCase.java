package com.krdx.inventario.domain.port.in;

import com.krdx.inventario.application.dto.CrearVarianteCommand;
import com.krdx.inventario.application.dto.VarianteResponse;

public interface CrearVarianteUseCase {
    VarianteResponse crear(CrearVarianteCommand cmd);
}
