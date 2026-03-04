package com.krdx.catalogo.domain.exception;

import java.util.UUID;

public class CategoriaNotFoundException extends RuntimeException {
    public CategoriaNotFoundException(UUID id) {
        super("Categoría no encontrada con id: " + id);
    }
}
