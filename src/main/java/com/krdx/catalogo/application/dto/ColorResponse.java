package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.Color;

import java.util.UUID;

public record ColorResponse(
        UUID id,
        String nombre,
        String hexCode,
        boolean activo) {
    public static ColorResponse from(Color c) {
        return new ColorResponse(c.getId(), c.getNombre(), c.getHexCode(), c.isActivo());
    }
}
