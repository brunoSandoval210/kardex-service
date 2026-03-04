package com.krdx.catalogo.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.krdx.catalogo.domain.model.Color;

public interface ColorRepositoryPort {
    Optional<Color> findById(UUID id);

    Color save(Color color);

    List<Color> findAllActivos();
    
    org.springframework.data.domain.Page<Color> findAll(org.springframework.data.domain.Pageable pageable, String nombre, Boolean activo);
}
