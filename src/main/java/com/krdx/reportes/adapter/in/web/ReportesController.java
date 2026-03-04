package com.krdx.reportes.adapter.in.web;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krdx.reportes.application.dto.DashboardMetricasResponse;
import com.krdx.reportes.application.dto.MovimientoRecienteResponse;
import com.krdx.reportes.application.dto.StockCriticoResponse;
import com.krdx.reportes.application.dto.TopProductoResponse;
import com.krdx.reportes.domain.port.in.ConsultarReportesUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/reportes")
public class ReportesController {

    private final ConsultarReportesUseCase reportesUseCase;

    public ReportesController(ConsultarReportesUseCase reportesUseCase) {
        this.reportesUseCase = reportesUseCase;
    }

    private YearMonth parsearMes(String mesStr) {
        if (mesStr == null || mesStr.isBlank()) {
            return YearMonth.now();
        }
        try {
            return YearMonth.parse(mesStr, DateTimeFormatter.ofPattern("yyyy-MM"));
        } catch (Exception e) {
            return YearMonth.now(); // fallback or could throw BadRequest
        }
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardMetricasResponse>> dashboard(
            @RequestParam(required = false) String mes,
            HttpServletRequest req) {
        YearMonth yearMonth = parsearMes(mes);
        return ResponseEntity.ok(ApiResponse.success(
                reportesUseCase.calcularDashboard(yearMonth),
                "Dashboard generado", req.getRequestURI(), 200));
    }

    @GetMapping("/top-productos")
    public ResponseEntity<ApiResponse<List<TopProductoResponse>>> topProductos(
            @RequestParam(required = false) String mes,
            @RequestParam(defaultValue = "5") int limit,
            HttpServletRequest req) {
        YearMonth yearMonth = parsearMes(mes);
        return ResponseEntity.ok(ApiResponse.success(
                reportesUseCase.calcularTopProductos(yearMonth, limit),
                "Top productos generado", req.getRequestURI(), 200));
    }

    @GetMapping("/stock-critico")
    public ResponseEntity<ApiResponse<List<StockCriticoResponse>>> stockCritico(HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(
                reportesUseCase.calcularStockCritico(),
                "Stock crítico generado", req.getRequestURI(), 200));
    }

    @GetMapping("/movimientos-recientes")
    public ResponseEntity<ApiResponse<List<MovimientoRecienteResponse>>> movimientosRecientes(
            @RequestParam(defaultValue = "10") int limit,
            HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(
                reportesUseCase.obtenerMovimientosRecientes(limit),
                "Movimientos recientes generados", req.getRequestURI(), 200));
    }
}
