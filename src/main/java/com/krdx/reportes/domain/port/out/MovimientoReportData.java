package com.krdx.reportes.domain.port.out;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.krdx.inventario.domain.model.TipoMovimiento;

public record MovimientoReportData(
    UUID id,
    UUID idVariante,
    TipoMovimiento tipo,
    int cantidad,
    BigDecimal costoUnitario,
    BigDecimal cppResultante,
    LocalDateTime fechaHora
) {}
