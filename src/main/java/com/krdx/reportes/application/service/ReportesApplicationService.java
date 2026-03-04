package com.krdx.reportes.application.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.krdx.inventario.domain.model.TipoMovimiento;
import com.krdx.reportes.application.dto.DashboardMetricasResponse;
import com.krdx.reportes.application.dto.MovimientoRecienteResponse;
import com.krdx.reportes.application.dto.StockCriticoResponse;
import com.krdx.reportes.application.dto.TopProductoResponse;
import com.krdx.reportes.domain.port.in.ConsultarReportesUseCase;
import com.krdx.reportes.domain.port.out.MovimientoReportData;
import com.krdx.reportes.domain.port.out.MovimientoReportesPort;
import com.krdx.reportes.domain.port.out.ProductoReportData;
import com.krdx.reportes.domain.port.out.ProductoReportesPort;
import com.krdx.reportes.domain.port.out.VarianteReportData;
import com.krdx.reportes.domain.port.out.VarianteReportesPort;

@Service
public class ReportesApplicationService implements ConsultarReportesUseCase {

    private final MovimientoReportesPort movimientoPort;
    private final VarianteReportesPort variantePort;
    private final ProductoReportesPort productoPort;

    public ReportesApplicationService(MovimientoReportesPort movimientoPort,
                                      VarianteReportesPort variantePort,
                                      ProductoReportesPort productoPort) {
        this.movimientoPort = movimientoPort;
        this.variantePort = variantePort;
        this.productoPort = productoPort;
    }

    private BigDecimal obtenerPrecioVenta(UUID idVariante, List<VarianteReportData> variantes, List<ProductoReportData> productos) {
        VarianteReportData variante = variantes.stream()
                .filter(v -> v.idVariante().equals(idVariante)).findFirst().orElse(null);
        if (variante != null) {
            if (variante.precioVentaEspecifico() != null) {
                return variante.precioVentaEspecifico();
            }
            ProductoReportData producto = productos.stream()
                    .filter(p -> p.id().equals(variante.idProducto())).findFirst().orElse(null);
            if (producto != null && producto.precioVentaEstandar() != null) {
                return producto.precioVentaEstandar();
            }
        }
        return BigDecimal.ZERO;
    }

    @Override
    public DashboardMetricasResponse calcularDashboard(YearMonth mes) {
        List<MovimientoReportData> movimientos = movimientoPort.findByMes(mes);
        List<VarianteReportData> variantes = variantePort.findAllActivas();
        List<ProductoReportData> productos = productoPort.findAllActivos();

        BigDecimal ingresosVentas = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.SALIDA)
                .map(m -> {
                    BigDecimal precio = obtenerPrecioVenta(m.idVariante(), variantes, productos);
                    return precio.multiply(BigDecimal.valueOf(Math.abs(m.cantidad())));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal costoMerma = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.MERMA)
                .map(m -> {
                    BigDecimal costo = m.cppResultante() != null ? m.cppResultante() : BigDecimal.ZERO;
                    return costo.multiply(BigDecimal.valueOf(Math.abs(m.cantidad())));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal gastosCompras = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.ENTRADA)
                .map(m -> {
                    BigDecimal costoAplicable = m.costoUnitario() != null ? m.costoUnitario() : 
                                               (m.cppResultante() != null ? m.cppResultante() : BigDecimal.ZERO);
                    return costoAplicable.multiply(BigDecimal.valueOf(m.cantidad()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal gananciaBruta = ingresosVentas.subtract(gastosCompras).subtract(costoMerma);

        BigDecimal margenPorcentaje = BigDecimal.ZERO;
        if (ingresosVentas.compareTo(BigDecimal.ZERO) > 0) {
            margenPorcentaje = gananciaBruta.divide(ingresosVentas, 3, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)).setScale(1, RoundingMode.HALF_UP);
        }

        BigDecimal valorTotalInventario = variantes.stream()
                .map(v -> v.costoCpp() != null ? v.costoCpp().multiply(BigDecimal.valueOf(v.stockDisponible())) : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int totalMovimientosMes = movimientos.size();
        int totalVariantesActivas = variantes.size();
        int totalVariantesEnAlerta = (int) variantes.stream()
                .filter(v -> v.stockDisponible() <= v.stockMinimo())
                .count();

        int unidadesVendidas = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.SALIDA)
                .mapToInt(m -> Math.abs(m.cantidad()))
                .sum();

        int unidadesMerma = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.MERMA)
                .mapToInt(m -> Math.abs(m.cantidad()))
                .sum();

        int unidadesIngresadas = movimientos.stream()
                .filter(m -> m.tipo() == TipoMovimiento.ENTRADA)
                .mapToInt(MovimientoReportData::cantidad)
                .sum();

        return new DashboardMetricasResponse(
                mes,
                ingresosVentas.setScale(2, RoundingMode.HALF_UP),
                gastosCompras.setScale(2, RoundingMode.HALF_UP),
                costoMerma.setScale(2, RoundingMode.HALF_UP),
                gananciaBruta.setScale(2, RoundingMode.HALF_UP),
                margenPorcentaje,
                valorTotalInventario.setScale(2, RoundingMode.HALF_UP),
                totalMovimientosMes,
                totalVariantesActivas,
                totalVariantesEnAlerta,
                unidadesVendidas,
                unidadesMerma,
                unidadesIngresadas
        );
    }

    @Override
    public List<TopProductoResponse> calcularTopProductos(YearMonth mes, int limit) {
        List<MovimientoReportData> movimientos = movimientoPort.findByMes(mes);

        List<VarianteReportData> variantes = variantePort.findAllActivas();
        List<ProductoReportData> productos = productoPort.findAllActivos();
        
        Map<UUID, UUID> varianteProductoMap = variantes.stream()
                .collect(Collectors.toMap(VarianteReportData::idVariante, VarianteReportData::idProducto));

        Map<UUID, Integer> unidadesPorProducto = new HashMap<>();
        Map<UUID, BigDecimal> ingresosPorProducto = new HashMap<>();

        for (MovimientoReportData mov : movimientos) {
            if (mov.tipo() == TipoMovimiento.SALIDA) {
                UUID idProducto = varianteProductoMap.get(mov.idVariante());
                if (idProducto != null) {
                    int absCantidad = Math.abs(mov.cantidad());
                    unidadesPorProducto.merge(idProducto, absCantidad, (a, b) -> a + b);
                    
                    BigDecimal precio = obtenerPrecioVenta(mov.idVariante(), variantes, productos);
                    BigDecimal ingreso = precio.multiply(BigDecimal.valueOf(absCantidad));
                    ingresosPorProducto.merge(idProducto, ingreso, BigDecimal::add);
                }
            }
        }

        return unidadesPorProducto.entrySet().stream()
                .sorted(Map.Entry.<UUID, Integer>comparingByValue().reversed())
                .limit(limit)
                .map(entry -> {
                    UUID idProducto = entry.getKey();
                    int unidades = entry.getValue();
                    BigDecimal ingreso = ingresosPorProducto.getOrDefault(idProducto, BigDecimal.ZERO);
                    ProductoReportData prod = productoPort.findById(idProducto).orElse(new ProductoReportData(idProducto, "Desconocido", "", BigDecimal.ZERO));
                    return new TopProductoResponse(idProducto, prod.nombre(), prod.emojiIcono(), unidades, ingreso.setScale(2, RoundingMode.HALF_UP));
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<StockCriticoResponse> calcularStockCritico() {
        return variantePort.findAllActivas().stream()
                .filter(v -> v.stockDisponible() <= v.stockMinimo())
                .map(v -> {
                    ProductoReportData prod = productoPort.findById(v.idProducto()).orElse(new ProductoReportData(v.idProducto(), "Desconocido", "", BigDecimal.ZERO));
                    int deficit = Math.max(0, v.stockMinimo() - v.stockDisponible());
                    return new StockCriticoResponse(
                            v.idVariante(), v.sku(), v.idProducto(),
                            prod.nombre(), prod.emojiIcono(),
                            v.stockDisponible(), v.stockMinimo(), deficit
                    );
                })
                .sorted(Comparator.comparingInt(StockCriticoResponse::deficit).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<MovimientoRecienteResponse> obtenerMovimientosRecientes(int limit) {
        List<MovimientoReportData> movimientos = movimientoPort.findRecientes(limit);
        List<VarianteReportData> variantes = variantePort.findAllActivas();
        Map<UUID, VarianteReportData> varianteMap = variantes.stream()
                .collect(Collectors.toMap(VarianteReportData::idVariante, v -> v));

        return movimientos.stream()
                .map(mov -> {
                    VarianteReportData var = varianteMap.get(mov.idVariante());
                    String sku = var != null ? var.sku() : "Desconocido";
                    String nombreProd = "Desconocido";
                    String emojiIcono = "";
                    if (var != null) {
                        ProductoReportData prod = productoPort.findById(var.idProducto()).orElse(null);
                        if (prod != null) {
                            nombreProd = prod.nombre();
                            emojiIcono = prod.emojiIcono();
                        }
                    }
                    return new MovimientoRecienteResponse(
                            mov.id(), mov.idVariante(), sku, nombreProd, emojiIcono,
                            mov.fechaHora(), mov.tipo(), mov.cantidad(), mov.cppResultante()
                    );
                })
                .collect(Collectors.toList());
    }
}
