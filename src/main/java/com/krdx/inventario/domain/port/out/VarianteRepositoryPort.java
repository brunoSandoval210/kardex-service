package com.krdx.inventario.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.krdx.inventario.domain.model.Variante;

public interface VarianteRepositoryPort {
    Optional<Variante> findById(UUID id);

    Variante save(Variante variante);

    boolean existsBySku(String sku);

    List<Variante> findByProductoColorTalla(UUID idProd, UUID idCol, UUID idTal);

    List<Variante> findAllActivasByProducto(UUID idProducto);

    List<Variante> findAllActivasByMinStock();
    
    org.springframework.data.domain.Page<Variante> findAll(com.krdx.inventario.application.dto.VarianteFiltros filtros, org.springframework.data.domain.Pageable pageable);
}
