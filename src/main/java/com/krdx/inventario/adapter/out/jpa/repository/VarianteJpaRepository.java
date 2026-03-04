package com.krdx.inventario.adapter.out.jpa.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.krdx.inventario.adapter.out.jpa.entity.VarianteEntity;

public interface VarianteJpaRepository extends JpaRepository<VarianteEntity, UUID>, JpaSpecificationExecutor<VarianteEntity> {
    boolean existsBySku(String sku);

    @Query("SELECT v FROM VarianteEntity v WHERE v.idProducto = :idProd AND v.idColor = :idCol AND v.idTalla = :idTal")
    List<VarianteEntity> findByProductoColorTalla(UUID idProd, UUID idCol, UUID idTal);

    List<VarianteEntity> findAllByIdProductoAndActivoTrue(UUID idProducto);

    @Query("SELECT v FROM VarianteEntity v WHERE v.stockDisponible< v.stockMinimo")
    List<VarianteEntity> findAllActivasByMinStock();

    List<VarianteEntity> findAllByActivoTrue();
}
