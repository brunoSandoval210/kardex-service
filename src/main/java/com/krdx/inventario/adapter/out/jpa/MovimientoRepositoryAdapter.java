package com.krdx.inventario.adapter.out.jpa;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.krdx.inventario.adapter.out.jpa.mapper.MovimientoMapper;
import com.krdx.inventario.adapter.out.jpa.repository.MovimientoJpaRepository;
import com.krdx.inventario.domain.model.Movimiento;
import com.krdx.inventario.domain.port.out.MovimientoRepositoryPort;

@Component
public class MovimientoRepositoryAdapter implements MovimientoRepositoryPort {

    private final MovimientoJpaRepository repository;
    private final MovimientoMapper mapper;

    public MovimientoRepositoryAdapter(MovimientoJpaRepository repository, MovimientoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Movimiento save(Movimiento movimiento) {
        return mapper.toDomain(repository.save(mapper.toEntity(movimiento)));
    }

    @Override
    public List<Movimiento> findByVarianteId(UUID idVariante) {
        return repository.findAllByIdVariante(idVariante).stream().map(mapper::toDomain).toList();
    }

    @Override
    public org.springframework.data.domain.Page<Movimiento> findByVarianteId(UUID idVariante, org.springframework.data.domain.Pageable pageable, String tipo, LocalDate fechaInicio, LocalDate fechaFin) {
        org.springframework.data.jpa.domain.Specification<com.krdx.inventario.adapter.out.jpa.entity.MovimientoEntity> specification = ((root, criteriaQuery, criteriaBuilder) -> {
            java.util.List<jakarta.persistence.criteria.Predicate> predicates = new java.util.ArrayList<>();
            
            predicates.add(criteriaBuilder.equal(root.get("idVariante"), idVariante));

            if (tipo != null && !tipo.isBlank()) {
                predicates.add(criteriaBuilder.equal(root.get("tipo"), com.krdx.inventario.domain.model.TipoMovimiento.valueOf(tipo)));
            }
            if (fechaInicio != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("fechaHora"), fechaInicio.atStartOfDay()));
            }
            if (fechaFin != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("fechaHora"), fechaFin.atTime(23, 59, 59)));
            }
            
            return criteriaBuilder.and(predicates.toArray(jakarta.persistence.criteria.Predicate[]::new));
        });
        return repository.findAll(specification, pageable).map(mapper::toDomain);
    }
}
