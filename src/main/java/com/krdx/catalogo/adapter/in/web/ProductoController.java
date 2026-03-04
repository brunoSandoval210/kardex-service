package com.krdx.catalogo.adapter.in.web;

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

import com.krdx.catalogo.application.dto.ActualizarProductoCommand;
import com.krdx.catalogo.application.dto.CrearProductoCommand;
import com.krdx.catalogo.application.dto.ProductoFiltros;
import com.krdx.catalogo.application.dto.ProductoResponse;
import com.krdx.catalogo.domain.port.in.ActualizarProductoUseCase;
import com.krdx.catalogo.domain.port.in.CrearProductoUseCase;
import com.krdx.catalogo.domain.port.in.DesactivarProductoUseCase;
import com.krdx.catalogo.domain.port.in.ListarProductosUseCase;
import com.krdx.catalogo.domain.port.in.ObtenerProductoUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    private final CrearProductoUseCase crearUseCase;
    private final ObtenerProductoUseCase obtenerUseCase;
    private final ListarProductosUseCase listarUseCase;
    private final ActualizarProductoUseCase actualizarUseCase;
    private final DesactivarProductoUseCase desactivarUseCase;

    public ProductoController(CrearProductoUseCase crearUseCase, ObtenerProductoUseCase obtenerUseCase,
            ListarProductosUseCase listarUseCase, ActualizarProductoUseCase actualizarUseCase,
            DesactivarProductoUseCase desactivarUseCase) {
        this.crearUseCase = crearUseCase;
        this.obtenerUseCase = obtenerUseCase;
        this.listarUseCase = listarUseCase;
        this.actualizarUseCase = actualizarUseCase;
        this.desactivarUseCase = desactivarUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductoResponse>> crear(@Valid @RequestBody CrearProductoCommand cmd,
            HttpServletRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(crearUseCase.crear(cmd), "Producto creado exitosamente", req.getRequestURI(),
                        201));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<ProductoResponse>>> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) UUID idCategoria,
            @RequestParam(required = false) Boolean activo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            HttpServletRequest req) {
        
        ProductoFiltros filtros = new ProductoFiltros(nombre, idCategoria, activo);
        return ResponseEntity
                .ok(ApiResponse.success(listarUseCase.listar(filtros, page, size, sort, dir), "Productos obtenidos", req.getRequestURI(), 200));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductoResponse>> obtener(@PathVariable UUID id, HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(obtenerUseCase.obtener(id), "Producto obtenido", req.getRequestURI(), 200));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductoResponse>> actualizar(@PathVariable UUID id,
            @RequestBody ActualizarProductoCommand cmd, HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Producto actualizado",
                req.getRequestURI(), 200));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> actualizarStatus(@PathVariable UUID id, HttpServletRequest req) {
        desactivarUseCase.desactivar(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Producto actualizado", req.getRequestURI(), 200));
    }
}
