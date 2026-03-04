package com.krdx.inventario.application.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.inventario.application.dto.VarianteFiltros;
import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.inventario.domain.port.in.ListarVariantesUseCase;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import com.krdx.shared.dto.PageResponse;

@Service
@Transactional(readOnly = true)
public class ListarVariantesService implements ListarVariantesUseCase {

    private final VarianteRepositoryPort repositoryPort;
    private final com.krdx.inventario.domain.port.out.ObtenerProductoPort productoPort;

    public ListarVariantesService(VarianteRepositoryPort repositoryPort, com.krdx.inventario.domain.port.out.ObtenerProductoPort productoPort) {
        this.repositoryPort = repositoryPort;
        this.productoPort = productoPort;
    }

    @Override
    public PageResponse<VarianteResponse> listar(VarianteFiltros filtros, int page, int size) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "sku"));

        Page<com.krdx.inventario.domain.model.Variante> pageResult = repositoryPort.findAll(filtros, pageable);
        Page<VarianteResponse> responsePage = pageResult.map(variante -> {
            com.krdx.inventario.domain.port.out.ObtenerProductoPort.ProductoInfo producto = productoPort.findById(variante.getIdProducto())
                    .orElseThrow(() -> new com.krdx.inventario.domain.exception.ProductoNotFoundException(variante.getIdProducto()));
            return VarianteResponse.from(variante, producto.precioVentaEstandar());
        });

        return PageResponse.from(responsePage);
    }
}
