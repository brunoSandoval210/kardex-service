package com.krdx.catalogo.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.domain.port.in.ListarCategoriasActivasUseCase;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarCategoriasActivasService implements ListarCategoriasActivasUseCase {

    private final CategoriaRepositoryPort repositoryPort;

    public ListarCategoriasActivasService(CategoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<CategoriaResponse> listar() {
        return repositoryPort.findAllActivas().stream()
                .map(CategoriaResponse::from)
                .toList();
    }
}
