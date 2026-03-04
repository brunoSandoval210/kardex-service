package com.krdx.reportes.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.krdx.inventario.domain.model.TipoMovimiento;

public record MovimientoRecienteResponse(
    UUID idMovimiento,
    UUID idVariante,
    String sku,
    String nombreProducto,
    String emojiIcono,
    LocalDateTime fechaHora,
    TipoMovimiento tipo,
    int cantidad,
    BigDecimal cppResultante
) {}
