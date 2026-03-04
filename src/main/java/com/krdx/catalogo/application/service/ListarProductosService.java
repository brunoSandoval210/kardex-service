package com.krdx.catalogo.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.catalogo.domain.port.in.ListarProductosUseCase;
import com.krdx.catalogo.domain.port.out.ProductoRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarProductosService implements ListarProductosUseCase {

    private final ProductoRepositoryPort repositoryPort;

    public ListarProductosService(ProductoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public com.krdx.shared.dto.PageResponse<ProductoResponse> listar(com.krdx.catalogo.application.dto.ProductoFiltros filtros, int page, int size, String sort, String dir) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;
        
        org.springframework.data.domain.Sort.Direction direction = dir != null && dir.equalsIgnoreCase("desc") ? 
            org.springframework.data.domain.Sort.Direction.DESC : org.springframework.data.domain.Sort.Direction.ASC;
            
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(direction, sort != null ? sort : "id"));
        
        org.springframework.data.domain.Page<com.krdx.catalogo.domain.model.Producto> pageResult = repositoryPort.findAll(filtros, pageable);
        org.springframework.data.domain.Page<ProductoResponse> responsePage = pageResult.map(ProductoResponse::from);
        
        return com.krdx.shared.dto.PageResponse.from(responsePage);
    }
}
