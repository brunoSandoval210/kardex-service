package com.krdx.catalogo.adapter.in.internal;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.krdx.catalogo.adapter.out.jpa.repository.ProductoJpaRepository;
import com.krdx.reportes.domain.port.out.ProductoReportData;
import com.krdx.reportes.domain.port.out.ProductoReportesPort;

@Component
public class ProductoReportesInternalAdapter implements ProductoReportesPort {

    private final ProductoJpaRepository repository;

    public ProductoReportesInternalAdapter(ProductoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<ProductoReportData> findById(UUID idProducto) {
        return repository.findById(idProducto)
                .map(e -> new ProductoReportData(e.getId(), e.getNombre(), e.getEmojiIcono(), e.getPrecioVentaEstandar()));
    }

    @Override
    public List<ProductoReportData> findAllActivos() {
        return repository.findAllByActivoTrue().stream()
                .map(e -> new ProductoReportData(e.getId(), e.getNombre(), e.getEmojiIcono(), e.getPrecioVentaEstandar()))
                .collect(Collectors.toList());
    }
}
