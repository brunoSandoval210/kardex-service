package com.krdx.catalogo.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.krdx.catalogo.domain.model.Categoria;

public interface CategoriaRepositoryPort {
    Optional<Categoria> findById(UUID id);

    Categoria save(Categoria categoria);

    List<Categoria> findAllActivas();
    
    org.springframework.data.domain.Page<Categoria> findAll(org.springframework.data.domain.Pageable pageable, String nombre, Boolean activo);
}
