package com.krdx.catalogo.adapter.out.jpa.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.krdx.catalogo.adapter.out.jpa.entity.ColorEntity;

public interface ColorJpaRepository extends JpaRepository<ColorEntity, UUID>, JpaSpecificationExecutor<ColorEntity> {
    List<ColorEntity> findAllByActivoTrue();
}
