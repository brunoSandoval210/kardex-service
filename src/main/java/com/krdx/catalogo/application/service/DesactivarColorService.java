package com.krdx.catalogo.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Color;
import com.krdx.catalogo.domain.port.in.DesactivarColorUseCase;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;

@Service
@Transactional
public class DesactivarColorService implements DesactivarColorUseCase {

    private final ColorRepositoryPort repositoryPort;

    public DesactivarColorService(ColorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void desactivar(UUID id) {
        Color color = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        color.cambiarStatus();
        repositoryPort.save(color);
    }
}
