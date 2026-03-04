package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.ActualizarCategoriaCommand;
import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.model.Categoria;
import com.krdx.catalogo.domain.port.in.ActualizarCategoriaUseCase;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class ActualizarCategoriaService implements ActualizarCategoriaUseCase {

    private final CategoriaRepositoryPort repositoryPort;

    public ActualizarCategoriaService(CategoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public CategoriaResponse actualizar(UUID id, ActualizarCategoriaCommand cmd) {
        Categoria categoria = repositoryPort.findById(id)
                .orElseThrow(() -> new CategoriaNotFoundException(id));
        categoria.actualizar(cmd.nombre(), cmd.descripcion());
        return CategoriaResponse.from(repositoryPort.save(categoria));
    }
}
