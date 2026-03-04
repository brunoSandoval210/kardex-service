package com.krdx.proveedores.adapter.in.web;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PatchMapping;

import com.krdx.proveedores.application.dto.ActualizarProveedorCommand;
import com.krdx.proveedores.application.dto.CrearProveedorCommand;
import com.krdx.proveedores.application.dto.ProveedorResponse;
import com.krdx.proveedores.domain.port.in.ActualizarProveedorUseCase;
import com.krdx.proveedores.domain.port.in.CrearProveedorUseCase;
import com.krdx.proveedores.domain.port.in.DesactivarProveedorUseCase;
import com.krdx.proveedores.domain.port.in.ListarProveedoresActivosUseCase;
import com.krdx.proveedores.domain.port.in.ListarProveedoresUseCase;
import com.krdx.proveedores.domain.port.in.ObtenerProveedorUseCase;
import com.krdx.shared.web.response.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/proveedores")
public class ProveedorController {

    private final CrearProveedorUseCase crearUseCase;
    private final ObtenerProveedorUseCase obtenerUseCase;
    private final ListarProveedoresUseCase listarUseCase;
    private final ActualizarProveedorUseCase actualizarUseCase;
    private final DesactivarProveedorUseCase desactivarUseCase;
    private final ListarProveedoresActivosUseCase listarActivosUseCase;

    public ProveedorController(CrearProveedorUseCase crearUseCase, ObtenerProveedorUseCase obtenerUseCase,
            ListarProveedoresUseCase listarUseCase, ActualizarProveedorUseCase actualizarUseCase,
            DesactivarProveedorUseCase desactivarUseCase, ListarProveedoresActivosUseCase listarActivosUseCase) {
        this.crearUseCase = crearUseCase;
        this.obtenerUseCase = obtenerUseCase;
        this.listarUseCase = listarUseCase;
        this.actualizarUseCase = actualizarUseCase;
        this.desactivarUseCase = desactivarUseCase;
        this.listarActivosUseCase = listarActivosUseCase;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProveedorResponse>> crear(@Valid @RequestBody CrearProveedorCommand cmd,
            HttpServletRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(crearUseCase.crear(cmd), "Proveedor creado exitosamente", req.getRequestURI(),
                        201));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<com.krdx.shared.dto.PageResponse<ProveedorResponse>>> listar(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(required = false) String razonSocial,
            @RequestParam(required = false) String rucNif,
            @RequestParam(required = false) Boolean activo,
            HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarUseCase.listar(page, size, sort, dir, razonSocial, rucNif, activo), "Proveedores obtenidos", req.getRequestURI(), 200));
    }

    @GetMapping("/activos")
    public ResponseEntity<ApiResponse<List<ProveedorResponse>>> listarActivos(HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(listarActivosUseCase.listar(), "Proveedores activos obtenidos", req.getRequestURI(), 200));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProveedorResponse>> obtener(@PathVariable UUID id, HttpServletRequest req) {
        return ResponseEntity
                .ok(ApiResponse.success(obtenerUseCase.obtener(id), "Proveedor obtenido", req.getRequestURI(), 200));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProveedorResponse>> actualizar(@PathVariable UUID id,
            @RequestBody ActualizarProveedorCommand cmd, HttpServletRequest req) {
        return ResponseEntity.ok(ApiResponse.success(actualizarUseCase.actualizar(id, cmd), "Proveedor actualizado",
                req.getRequestURI(), 200));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Void>> desactivar(@PathVariable UUID id, HttpServletRequest req) {
        desactivarUseCase.desactivar(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Proveedor actualizado", req.getRequestURI(), 200));
    }
}
