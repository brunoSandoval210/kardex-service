package com.krdx.catalogo.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Talla;
import com.krdx.catalogo.domain.port.in.DesactivarTallaUseCase;
import com.krdx.catalogo.domain.port.out.TallaRepositoryPort;

@Service
@Transactional
public class DesactivarTallaService implements DesactivarTallaUseCase {

    private final TallaRepositoryPort repositoryPort;

    public DesactivarTallaService(TallaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void desactivar(UUID id) {
        Talla talla = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        talla.cambiarStatus();
        repositoryPort.save(talla);
    }
}
