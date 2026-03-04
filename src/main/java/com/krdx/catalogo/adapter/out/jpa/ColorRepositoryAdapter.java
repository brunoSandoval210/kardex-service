package com.krdx.catalogo.adapter.out.jpa;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.krdx.catalogo.adapter.out.jpa.entity.ColorEntity;
import com.krdx.catalogo.adapter.out.jpa.mapper.ColorMapper;
import com.krdx.catalogo.adapter.out.jpa.repository.ColorJpaRepository;
import com.krdx.catalogo.domain.model.Color;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;


@Component
public class ColorRepositoryAdapter implements ColorRepositoryPort {

    private final ColorJpaRepository repository;
    private final ColorMapper mapper;

    public ColorRepositoryAdapter(ColorJpaRepository repository, ColorMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Color> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Color save(Color color) {
        return mapper.toDomain(repository.save(mapper.toEntity(color)));
    }

    @Override
    public List<Color> findAllActivos() {
        return repository.findAllByActivoTrue().stream().map(mapper::toDomain).toList();
    }

    @Override
    public org.springframework.data.domain.Page<Color> findAll(org.springframework.data.domain.Pageable pageable, String nombre, Boolean activo) {
        Specification<ColorEntity> specification = ((root, criteriaQuery, criteriaBuilder) -> {
            java.util.List<jakarta.persistence.criteria.Predicate> predicates = new java.util.ArrayList<>();
            
            if (activo != null) {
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
