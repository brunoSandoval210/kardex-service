package com.krdx.inventario.adapter.in.internal;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.krdx.inventario.adapter.out.jpa.repository.VarianteJpaRepository;
import com.krdx.reportes.domain.port.out.VarianteReportData;
import com.krdx.reportes.domain.port.out.VarianteReportesPort;

@Component
public class VarianteReportesInternalAdapter implements VarianteReportesPort {

    private final VarianteJpaRepository repository;

    public VarianteReportesInternalAdapter(VarianteJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<VarianteReportData> findAllActivas() {
        return repository.findAllByActivoTrue().stream()
                .map(e -> new VarianteReportData(
                        e.getId(), e.getSku(), e.getIdProducto(),
                        e.getStockDisponible(), e.getStockMinimo(),
                        e.getCostoCpp(), e.getPrecioVentaEspecifico()
                ))
                .collect(Collectors.toList());
    }
}
