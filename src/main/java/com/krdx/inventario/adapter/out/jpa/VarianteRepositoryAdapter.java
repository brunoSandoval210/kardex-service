package com.krdx.inventario.adapter.out.jpa;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.krdx.inventario.adapter.out.jpa.mapper.VarianteMapper;
import com.krdx.inventario.adapter.out.jpa.repository.VarianteJpaRepository;
import com.krdx.inventario.domain.model.Variante;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;

@Component
public class VarianteRepositoryAdapter implements VarianteRepositoryPort {

    private final VarianteJpaRepository repository;
    private final VarianteMapper mapper;

    public VarianteRepositoryAdapter(VarianteJpaRepository repository, VarianteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Variante> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Variante save(Variante variante) {
        return mapper.toDomain(repository.save(mapper.toEntity(variante)));
    }

    @Override
    public boolean existsBySku(String sku) {
        return repository.existsBySku(sku);
    }

    @Override
    public List<Variante> findByProductoColorTalla(UUID idProd, UUID idCol, UUID idTal) {
        return repository.findByProductoColorTalla(idProd, idCol, idTal).stream()
                .map(mapper::toDomain).toList();
    }

    @Override
    public List<Variante> findAllActivasByProducto(UUID idProducto) {
        return repository.findAllByIdProductoAndActivoTrue(idProducto).stream()
                .map(mapper::toDomain).toList();
    }

    @Override
    public List<Variante> findAllActivasByMinStock() {
        return repository.findAllActivasByMinStock().stream()
                .map(mapper::toDomain).toList();
    }

    @Override
    public org.springframework.data.domain.Page<Variante> findAll(com.krdx.inventario.application.dto.VarianteFiltros filtros, org.springframework.data.domain.Pageable pageable) {
        org.springframework.data.jpa.domain.Specification<com.krdx.inventario.adapter.out.jpa.entity.VarianteEntity> spec = (root, query, cb) -> {
            java.util.List<jakarta.persistence.criteria.Predicate> predicates = new java.util.ArrayList<>();
            if (filtros.idProducto() != null) {
                predicates.add(cb.equal(root.get("idProducto"), filtros.idProducto()));
            }
            if (filtros.idColor() != null) {
                predicates.add(cb.equal(root.get("idColor"), filtros.idColor()));
            }
            if (filtros.idTalla() != null) {
                predicates.add(cb.equal(root.get("idTalla"), filtros.idTalla()));
            }
            if (filtros.idProveedor() != null) {
                predicates.add(cb.equal(root.get("idProveedor"), filtros.idProveedor()));
            }
            if (filtros.activo() != null) {
                predicates.add(cb.equal(root.get("activo"), filtros.activo()));
            }
            return cb.and(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
        };
        return repository.findAll(spec, pageable).map(mapper::toDomain);
    }
}
