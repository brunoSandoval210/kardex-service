package com.krdx.reportes.domain.port.in;

import java.time.YearMonth;
import java.util.List;

import com.krdx.reportes.application.dto.DashboardMetricasResponse;
import com.krdx.reportes.application.dto.MovimientoRecienteResponse;
import com.krdx.reportes.application.dto.StockCriticoResponse;
import com.krdx.reportes.application.dto.TopProductoResponse;

public interface ConsultarReportesUseCase {
    DashboardMetricasResponse calcularDashboard(YearMonth mes);
    List<TopProductoResponse> calcularTopProductos(YearMonth mes, int limit);
    List<StockCriticoResponse> calcularStockCritico();
    List<MovimientoRecienteResponse> obtenerMovimientosRecientes(int limit);
}
