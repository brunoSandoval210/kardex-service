package com.krdx.reportes.domain.port.out;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductoReportData(
    UUID id,
    String nombre,
    String emojiIcono,
    BigDecimal precioVentaEstandar
) {}
