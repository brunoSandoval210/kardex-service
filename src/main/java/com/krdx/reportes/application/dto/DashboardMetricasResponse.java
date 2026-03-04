package com.krdx.reportes.application.dto;

import java.math.BigDecimal;
import java.time.YearMonth;

public record DashboardMetricasResponse(
    YearMonth mes,
    BigDecimal ingresosVentas,
    BigDecimal gastosCompras,
    BigDecimal costoMerma,
    BigDecimal gananciaBruta,
    BigDecimal margenPorcentaje,
    BigDecimal valorTotalInventario,
    int totalMovimientosMes,
    int totalVariantesActivas,
    int totalVariantesEnAlerta,
    int unidadesVendidas,
    int unidadesMerma,
    int unidadesIngresadas
) {}
