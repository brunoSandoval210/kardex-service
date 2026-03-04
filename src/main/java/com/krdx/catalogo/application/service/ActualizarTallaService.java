package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ActualizarTallaCommand;
import com.krdx.catalogo.application.dto.TallaResponse;
import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.port.in.ActualizarTallaUseCase;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class ActualizarTallaService implements ActualizarTallaUseCase {

    private final TallaRepositoryPort repositoryPort;

    public ActualizarTallaService(TallaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public TallaResponse actualizar(UUID id, ActualizarTallaCommand cmd) {
        Talla talla = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        talla.actualizar(cmd.valor(), cmd.tipo(), cmd.ordenVisual());
        return TallaResponse.from(repositoryPort.save(talla));
    }
}
