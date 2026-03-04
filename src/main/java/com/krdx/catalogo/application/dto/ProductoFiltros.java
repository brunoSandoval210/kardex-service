package com.krdx.catalogo.application.dto;

import java.util.UUID;

public record ProductoFiltros(
    String nombre,
    UUID idCategoria,
    Boolean activo
) {}
