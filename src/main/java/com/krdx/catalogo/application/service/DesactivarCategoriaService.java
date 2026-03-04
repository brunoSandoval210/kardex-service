package com.krdx.catalogo.application.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Categoria;
import com.krdx.catalogo.domain.port.in.DesactivarCategoriaUseCase;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;

@Service
@Transactional
public class DesactivarCategoriaService implements DesactivarCategoriaUseCase {

    private final CategoriaRepositoryPort repositoryPort;

    public DesactivarCategoriaService(CategoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void desactivar(UUID id) {
        Categoria categoria = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        categoria.cambiarStatus();
        repositoryPort.save(categoria);
    }
}
