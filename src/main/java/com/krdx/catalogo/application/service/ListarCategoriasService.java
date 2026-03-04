package com.krdx.catalogo.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.domain.port.in.ListarCategoriasUseCase;
import com.krdx.catalogo.domain.port.out.CategoriaRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarCategoriasService implements ListarCategoriasUseCase {

    private final CategoriaRepositoryPort repositoryPort;

    public ListarCategoriasService(CategoriaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public com.krdx.shared.dto.PageResponse<CategoriaResponse> listar(int page, int size, String sort, String dir, String nombre, Boolean activo) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;
        
        org.springframework.data.domain.Sort.Direction direction = dir != null && dir.equalsIgnoreCase("desc") ? 
            org.springframework.data.domain.Sort.Direction.DESC : org.springframework.data.domain.Sort.Direction.ASC;
            
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(direction, sort != null ? sort : "id"));
        
        org.springframework.data.domain.Page<com.krdx.catalogo.domain.model.Categoria> pageResult = repositoryPort.findAll(pageable, nombre, activo);
        org.springframework.data.domain.Page<CategoriaResponse> responsePage = pageResult.map(CategoriaResponse::from);
        
        return com.krdx.shared.dto.PageResponse.from(responsePage);
    }
}
