package com.krdx.inventario.application.dto;

import java.util.UUID;

public record VarianteFiltros(
    UUID idProducto,
    UUID idColor,
    UUID idTalla,
    UUID idProveedor,
    Boolean activo
) {}
