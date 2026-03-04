package com.krdx.catalogo.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.model.TipoTalla;

public interface TallaRepositoryPort {
    Optional<Talla> findById(UUID id);

    Talla save(Talla talla);

    List<Talla> findAllActivas();
    
    Page<Talla> findAll(Pageable pageable, TipoTalla tipo, Boolean activo);
}
