package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ActualizarColorCommand;
import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Color;
import com.krdx.catalogo.domain.port.in.ActualizarColorUseCase;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class ActualizarColorService implements ActualizarColorUseCase {

    private final ColorRepositoryPort repositoryPort;

    public ActualizarColorService(ColorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public ColorResponse actualizar(UUID id, ActualizarColorCommand cmd) {
        Color color = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        color.actualizar(cmd.nombre(), cmd.hexCode());
        return ColorResponse.from(repositoryPort.save(color));
    }
}
