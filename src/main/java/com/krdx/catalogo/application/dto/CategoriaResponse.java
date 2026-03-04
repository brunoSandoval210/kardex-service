package com.krdx.catalogo.application.dto;

import com.krdx.catalogo.domain.model.Categoria;

import java.util.UUID;

public record CategoriaResponse(
        UUID id,
        String nombre,
        String descripcion,
        boolean activo) {
    public static CategoriaResponse from(Categoria c) {
        return new CategoriaResponse(c.getId(), c.getNombre(), c.getDescripcion(), c.isActivo());
    }
}
