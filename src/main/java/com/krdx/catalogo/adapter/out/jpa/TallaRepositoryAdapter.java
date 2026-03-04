package com.krdx.catalogo.adapter.out.jpa;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.krdx.catalogo.adapter.out.jpa.entity.TallaEntity;
import com.krdx.catalogo.adapter.out.jpa.mapper.TallaMapper;
import com.krdx.catalogo.adapter.out.jpa.repository.TallaJpaRepository;
import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.model.TipoTalla;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;

import jakarta.persistence.criteria.Predicate;

@Component
public class TallaRepositoryAdapter implements TallaRepositoryPort {

    private final TallaJpaRepository repository;
    private final TallaMapper mapper;

    public TallaRepositoryAdapter(TallaJpaRepository repository, TallaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Talla> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Talla save(Talla talla) {
        return mapper.toDomain(repository.save(mapper.toEntity(talla)));
    }

    @Override
    public List<Talla> findAllActivas() {
        return repository.findAllByActivoTrue().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Page<Talla> findAll(Pageable pageable, TipoTalla tipo, Boolean activo) {
        Specification<TallaEntity> spc = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if(tipo != null) {
                predicates.add(criteriaBuilder.equal(root.get("tipo"), tipo));
            }
            if(activo != null) {
                predicates.add(criteriaBuilder.equal(root.get("activo"), activo));
            }
            return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
        };
        return repository.findAll(spc, pageable).map(mapper::toDomain);
    }
}
