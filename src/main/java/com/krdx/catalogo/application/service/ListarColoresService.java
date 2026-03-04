package com.krdx.catalogo.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.catalogo.application.dto.ColorResponse;
import com.krdx.catalogo.domain.port.in.ListarColoresUseCase;
import com.krdx.catalogo.domain.port.out.ColorRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarColoresService implements ListarColoresUseCase {

    private final ColorRepositoryPort repositoryPort;

    public ListarColoresService(ColorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public com.krdx.shared.dto.PageResponse<ColorResponse> listar(int page, int size, String sort, String dir, String nombre, Boolean activo) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;
        
        org.springframework.data.domain.Sort.Direction direction = dir != null && dir.equalsIgnoreCase("desc") ? 
            org.springframework.data.domain.Sort.Direction.DESC : org.springframework.data.domain.Sort.Direction.ASC;
            
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(direction, sort != null ? sort : "id"));
        
        org.springframework.data.domain.Page<com.krdx.catalogo.domain.model.Color> pageResult = repositoryPort.findAll(pageable, nombre, activo);
        org.springframework.data.domain.Page<ColorResponse> responsePage = pageResult.map(ColorResponse::from);
        
        return com.krdx.shared.dto.PageResponse.from(responsePage);
    }
}
