package com.krdx.catalogo.adapter.out.jpa;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.krdx.catalogo.adapter.out.jpa.entity.CategoriaEntity;
import com.krdx.catalogo.adapter.out.jpa.mapper.CategoriaMapper;
import com.krdx.catalogo.adapter.out.jpa.repository.CategoriaJpaRepository;
import com.krdx.catalogo.domain.model.Categoria;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;

@Component
public class CategoriaRepositoryAdapter implements CategoriaRepositoryPort {

    private final CategoriaJpaRepository repository;
    private final CategoriaMapper mapper;

    public CategoriaRepositoryAdapter(CategoriaJpaRepository repository, CategoriaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Categoria> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Categoria save(Categoria categoria) {
        return mapper.toDomain(repository.save(mapper.toEntity(categoria)));
    }

    @Override
    public List<Categoria> findAllActivas() {
        return repository.findAllByActivoTrue().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Page<Categoria> findAll(Pageable pageable, String nombre, Boolean activo) {
        Specification<CategoriaEntity> specification = ((root, criteriaQuery, criteriaBuilder) -> {
            java.util.List<jakarta.persistence.criteria.Predicate> predicates = new java.util.ArrayList<>();
            if(activo != null) {
                predicates.add(criteriaBuilder.equal(root.get("activo"), activo));
            }
            if (nombre != null && !nombre.isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("nombre")), 
                        "%" + nombre.toLowerCase() + "%"
                ));
            }
            return criteriaBuilder.and(predicates.toArray(jakarta.persistence.criteria.Predicate[]::new));
        });
        return repository.findAll(specification, pageable).map(mapper::toDomain);
    }
}
