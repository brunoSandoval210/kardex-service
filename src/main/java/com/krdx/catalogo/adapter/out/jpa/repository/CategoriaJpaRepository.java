package com.krdx.catalogo.adapter.out.jpa.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.krdx.catalogo.adapter.out.jpa.entity.CategoriaEntity;

public interface CategoriaJpaRepository extends JpaRepository<CategoriaEntity, UUID>, JpaSpecificationExecutor<CategoriaEntity> {
    List<CategoriaEntity> findAllByActivoTrue();
}
