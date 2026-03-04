package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.model.TipoTalla;

import java.util.UUID;

public record TallaResponse(
        UUID id,
        String valor,
        TipoTalla tipo,
        int ordenVisual,
        boolean activo) {
    public static TallaResponse from(Talla t) {
        return new TallaResponse(t.getId(), t.getValor(), t.getTipo(), t.getOrdenVisual(), t.isActivo());
    }
}
