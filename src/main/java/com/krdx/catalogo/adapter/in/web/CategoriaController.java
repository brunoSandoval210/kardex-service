package com.krdx.catalogo.adapter.in.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.krdx.catalogo.application.dto.ActualizarCategoriaCommand;
import com.krdx.catalogo.application.dto.CategoriaResponse;
import com.krdx.catalogo.application.dto.CrearCategoriaCommand;
import com.krdx.catalogo.domain.port.in.ActualizarCategoriaUseCase;
import com.krdx.catalogo.domain.port.in.CrearCategoriaUseCase;
import com.krdx.catalogo.domain.port.in.DesactivarCategoriaUseCase;
import com.krdx.catalogo.domain.port.in.ListarCategoriasActivasUseCase;
import com.krdx.catalogo.domain.port.in.ListarCategoriasUseCase;
import com.krdx.shared.dto.PageResponse;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {

    private final CrearCategoriaUseCase crearUseCase;
    private final ActualizarCategoriaUseCase actualizarUseCase;
    private final DesactivarCategoriaUseCase desactivarUseCase;
    private final ListarCategoriasUseCase listarUseCase;
    private final ListarCategoriasActivasUseCase listarActivasUseCase;

    public CategoriaController(CrearCategoriaUseCase crearUseCase,
            ActualizarCategoriaUseCase actualizarUseCase,
            DesactivarCategoriaUseCase desactivarUseCase,
            ListarCategoriasUseCase listarUseCase,
            ListarCategoriasActivasUseCase listarActivasUseCase) {
        this.crearUseCase = crearUseCase;
        this.actualizarUseCase = actualizarUseCase;
        this.desactivarUseCase = desactivarUseCase;
        this.listarUseCase = listarUseCase;
        this.listarActivasUseCase = listarActivasUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoriaResponse>> crear(@Valid @RequestBody CrearCategoriaCommand cmd,
            HttpServletRequest req) {
        CategoriaResponse response = crearUseCase.crear(cmd);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Categoría creada exitosamente", req.getRequestURI(), 201));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CategoriaResponse>>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "") String nombre,
            @RequestParam(required = false) Boolean activo,
            HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarUseCase.listar(page, size, sort, dir, nombre, activo), "Categorías obtenidas", req.getRequestURI(), 200));
    }

    @GetMapping("/activas")
    public ResponseEntity<ApiResponse<List<CategoriaResponse>>> listarActivas(HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarActivasUseCase.listar(), "Categorías activas obtenidas", req.getRequestURI(), 200));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoriaResponse>> actualizar(@PathVariable UUID id,
            @RequestBody ActualizarCategoriaCommand cmd,
            HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Categoría actualizada",
                req.getRequestURI(), 200));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> actualizarStatus(@PathVariable UUID id, HttpServletRequest req) {
        desactivarUseCase.desactivar(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Categoría actualizada", req.getRequestURI(), 200));
    }
}
