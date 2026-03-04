package com.krdx.catalogo.application.service;

import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.application.dto.CrearCategoriaCommand;
import com.krdx.catalogo.domain.model.Categoria;
import com.krdx.catalogo.domain.port.in.CrearCategoriaUseCase;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearCategoriaService implements CrearCategoriaUseCase {

    private final CategoriaRepositoryPort repositoryPort;

    public CrearCategoriaService(CategoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public CategoriaResponse crear(CrearCategoriaCommand cmd) {
        Categoria categoria = Categoria.of(cmd.nombre(), cmd.descripcion());
        return CategoriaResponse.from(repositoryPort.save(categoria));
    }
}
