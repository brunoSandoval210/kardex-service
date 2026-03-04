package com.krdx.reportes.domain.port.out;

import java.math.BigDecimal;
import java.util.UUID;

public record VarianteReportData(
    UUID idVariante,
    String sku,
    UUID idProducto,
    int stockDisponible,
    int stockMinimo,
    BigDecimal costoCpp,
    BigDecimal precioVentaEspecifico
) {}
