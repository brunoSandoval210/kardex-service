package com.krdx.inventario.adapter.out.jpa.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.krdx.inventario.adapter.out.jpa.entity.MovimientoEntity;

public interface MovimientoJpaRepository extends JpaRepository<MovimientoEntity, UUID>, JpaSpecificationExecutor<MovimientoEntity> {
    List<MovimientoEntity> findAllByIdVariante(UUID idVariante);

    org.springframework.data.domain.Page<MovimientoEntity> findAllByIdVariante(UUID idVariante, org.springframework.data.domain.Pageable pageable);

    List<MovimientoEntity> findAllByFechaHoraBetween(LocalDateTime start, LocalDateTime end);

    @Query(value = "SELECT * FROM movimientos ORDER BY fecha_hora DESC LIMIT :limit", nativeQuery = true)
    List<MovimientoEntity> findRecientesLimitada(@Param("limit") int limit);
}
