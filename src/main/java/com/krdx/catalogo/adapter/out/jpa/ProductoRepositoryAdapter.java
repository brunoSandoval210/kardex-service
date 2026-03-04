package com.krdx.catalogo.adapter.out.jpa;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.krdx.catalogo.adapter.out.jpa.entity.ProductoEntity;
import com.krdx.catalogo.adapter.out.jpa.mapper.ProductoMapper;
import com.krdx.catalogo.adapter.out.jpa.repository.ProductoJpaRepository;
import com.krdx.catalogo.application.dto.ProductoFiltros;
import com.krdx.catalogo.domain.model.Producto;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;

import jakarta.persistence.criteria.Predicate;

@Component
public class ProductoRepositoryAdapter implements ProductoRepositoryPort {

    private final ProductoJpaRepository repository;
    private final ProductoMapper mapper;

    public ProductoRepositoryAdapter(ProductoJpaRepository repository, ProductoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Producto> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Producto save(Producto producto) {
        return mapper.toDomain(repository.save(mapper.toEntity(producto)));
    }

    @Override
    public List<Producto> findAllActivos() {
        return repository.findAllByActivoTrue().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Page<Producto> findAll(ProductoFiltros filtros, Pageable pageable) {
        Specification<ProductoEntity> spec = (root, query, cb) -> {
            List<Predicate> predicates = new java.util.ArrayList<>();
            if (filtros.nombre() != null && !filtros.nombre().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("nombre")), "%" + filtros.nombre().toLowerCase() + "%"));
            }
            if (filtros.idCategoria() != null) {
                predicates.add(cb.equal(root.get("idCategoria"), filtros.idCategoria()));
            }
            if (filtros.activo() != null) {
                predicates.add(cb.equal(root.get("activo"), filtros.activo()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return repository.findAll(spec, pageable).map(mapper::toDomain);
    }
}
