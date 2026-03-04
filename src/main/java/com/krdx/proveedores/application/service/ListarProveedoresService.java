package com.krdx.proveedores.application.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.port.in.ListarProveedoresUseCase;
import com.krdx.proveedores.domain.port.out.ProveedorRepositoryPort;

@Service
@Transactional(readOnly = true)
public class ListarProveedoresService implements ListarProveedoresUseCase {
    private final ProveedorRepositoryPort repo;

    public ListarProveedoresService(ProveedorRepositoryPort repo) {
        this.repo = repo;
    }

    @Override
    public com.krdx.shared.dto.PageResponse<ProveedorResponse> listar(int page, int size, String sort, String dir, String razonSocial, String rucNif, Boolean activo) {
        if (size > 100) size = 100;
        if (page < 0) page = 0;
        
        org.springframework.data.domain.Sort.Direction direction = dir != null && dir.equalsIgnoreCase("desc") ? 
            org.springframework.data.domain.Sort.Direction.DESC : org.springframework.data.domain.Sort.Direction.ASC;
            
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size, org.springframework.data.domain.Sort.by(direction, sort != null ? sort : "id"));
        
        org.springframework.data.domain.Page<com.krdx.proveedores.domain.model.Proveedor> pageResult = repo.findAll(pageable, razonSocial, rucNif, activo);
        org.springframework.data.domain.Page<ProveedorResponse> responsePage = pageResult.map(ProveedorResponse::from);
        
        return com.krdx.shared.dto.PageResponse.from(responsePage);
    }
}
