package com.krdx.catalogo.adapter.out.jpa.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.krdx.catalogo.adapter.out.jpa.entity.TallaEntity;
import com.krdx.catalogo.domain.model.TipoTalla;

public interface TallaJpaRepository extends JpaRepository<TallaEntity, UUID>, JpaSpecificationExecutor<TallaEntity> {
    List<TallaEntity> findAllByActivoTrue();
    Page<TallaEntity> findAllByTipo(TipoTalla tipo, Pageable pageable);
}
