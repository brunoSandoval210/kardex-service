package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.application.dto.CrearColorCommand;
import com.krdx.catalogo.domain.model.Color;
import com.krdx.catalogo.domain.port.in.CrearColorUseCase;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearColorService implements CrearColorUseCase {

    private final ColorRepositoryPort repositoryPort;

    public CrearColorService(ColorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public ColorResponse crear(CrearColorCommand cmd) {
        Color color = Color.of(cmd.nombre(), cmd.hexCode());
        return ColorResponse.from(repositoryPort.save(color));
    }
}
