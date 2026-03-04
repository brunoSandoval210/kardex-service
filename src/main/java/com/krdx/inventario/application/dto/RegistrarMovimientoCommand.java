package com.krdx.inventario.application.dto;

import java.math.BigDecimal;

import com.krdx.inventario.domain.model.EstadoStock;
import com.krdx.inventario.domain.model.TipoMovimiento;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RegistrarMovimientoCommand(
        @NotNull TipoMovimiento tipo,
        @Positive int cantidad,
        BigDecimal costoUnitario,
        EstadoStock estadoOrigen,
        EstadoStock estadoDestino,
        String motivo) {
}
