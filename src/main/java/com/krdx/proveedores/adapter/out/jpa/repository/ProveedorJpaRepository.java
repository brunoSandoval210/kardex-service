package com.krdx.proveedores.adapter.out.jpa.repository;

import com.krdx.proveedores.adapter.out.jpa.entity.ProveedorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.UUID;

public interface ProveedorJpaRepository extends JpaRepository<ProveedorEntity, UUID>, JpaSpecificationExecutor<ProveedorEntity> {
    List<ProveedorEntity> findAllByActivoTrue();
}
