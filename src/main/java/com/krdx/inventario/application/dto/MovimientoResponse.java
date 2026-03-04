package com.krdx.inventario.application.dto;

import com.krdx.inventario.domain.model.EstadoStock;
import com.krdx.inventario.domain.model.Movimiento;
import com.krdx.inventario.domain.model.TipoMovimiento;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record MovimientoResponse(
        UUID id,
        UUID idVariante,
        LocalDateTime fechaHora,
        TipoMovimiento tipo,
        int cantidad,
        BigDecimal costoUnitario,
        BigDecimal cppResultante,
        EstadoStock estadoOrigen,
        EstadoStock estadoDestino,
        String motivo) {
    public static MovimientoResponse from(Movimiento m) {
        return new MovimientoResponse(m.getId(), m.getIdVariante(), m.getFechaHora(), m.getTipo(),
                m.getCantidad(), m.getCostoUnitario(), m.getCppResultante(),
                m.getEstadoOrigen(), m.getEstadoDestino(), m.getMotivo());
    }
}
