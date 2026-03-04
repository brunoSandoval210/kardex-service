package com.krdx.catalogo.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.krdx.catalogo.application.dto.ProductoFiltros;
import com.krdx.catalogo.domain.model.Producto;

public interface ProductoRepositoryPort {
    Optional<Producto> findById(UUID id);

    Producto save(Producto producto);

    List<Producto> findAllActivos();
    
    Page<Producto> findAll(ProductoFiltros filtros, Pageable pageable);
}
