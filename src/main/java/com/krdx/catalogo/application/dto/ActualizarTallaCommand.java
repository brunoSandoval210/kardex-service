package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.TipoTalla;

public record ActualizarTallaCommand(
        String valor,
        TipoTalla tipo,
        int ordenVisual) {
}
