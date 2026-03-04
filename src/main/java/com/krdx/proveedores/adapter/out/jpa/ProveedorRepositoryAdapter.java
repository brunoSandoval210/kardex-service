package com.krdx.proveedores.adapter.out.jpa;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import com.krdx.proveedores.adapter.out.jpa.entity.ProveedorEntity;
import com.krdx.proveedores.adapter.out.jpa.mapper.ProveedorMapper;
import com.krdx.proveedores.adapter.out.jpa.repository.ProveedorJpaRepository;
import com.krdx.proveedores.domain.model.Proveedor;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Component
public class ProveedorRepositoryAdapter implements ProveedorRepositoryPort {

    private final ProveedorJpaRepository repository;
    private final ProveedorMapper mapper;

    public ProveedorRepositoryAdapter(ProveedorJpaRepository repository, ProveedorMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Optional<Proveedor> findById(UUID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Proveedor save(Proveedor proveedor) {
        return mapper.toDomain(repository.save(mapper.toEntity(proveedor)));
    }

    @Override
    public List<Proveedor> findAllActivos() {
        return repository.findAllByActivoTrue().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Page<Proveedor> findAll(Pageable pageable, String razonSocial, String rucNif, Boolean activo) {
        Specification<ProveedorEntity> specification = ((root, criteriaQuery, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            
            if (razonSocial != null && !razonSocial.isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("razonSocial")), 
                        "%" + razonSocial.toLowerCase() + "%"
                ));
            }
            if (rucNif != null && !rucNif.isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("ruc")), 
                        "%" + rucNif.toLowerCase() + "%"
                ));
            }
            if (activo != null) {
                predicates.add(criteriaBuilder.equal(root.get("activo"), activo));
            }
            
            return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
        });
        return repository.findAll(specification, pageable).map(mapper::toDomain);
    }
}
