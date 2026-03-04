package com.krdx.shared.exception;

import com.krdx.catalogo.domain.exception.CategoriaNotFoundException;
import com.krdx.catalogo.domain.exception.ProductoNotFoundException;
import com.krdx.inventario.domain.exception.EstadoTransicionInvalidaException;
import com.krdx.inventario.domain.exception.SKUDuplicadoException;
import com.krdx.inventario.domain.exception.StockInsuficienteException;
import com.krdx.inventario.domain.exception.VarianteNotFoundException;
import com.krdx.proveedores.domain.exception.ProveedorNotFoundException;
import com.krdx.shared.web.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(StockInsuficienteException.class)
        public ResponseEntity<ApiResponse<Void>> handleStockInsuficiente(StockInsuficienteException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.UNPROCESSABLE_CONTENT)
                                .body(ApiResponse.error("STOCK_INSUFICIENTE", ex.getMessage(), req.getRequestURI(),
                                                422));
        }

        @ExceptionHandler(VarianteNotFoundException.class)
        public ResponseEntity<ApiResponse<Void>> handleVarianteNotFound(VarianteNotFoundException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(ApiResponse.error("VARIANTE_NOT_FOUND", ex.getMessage(), req.getRequestURI(),
                                                404));
        }

        @ExceptionHandler(ProductoNotFoundException.class)
        public ResponseEntity<ApiResponse<Void>> handleProductoNotFound(ProductoNotFoundException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(ApiResponse.error("PRODUCTO_NOT_FOUND", ex.getMessage(), req.getRequestURI(),
                                                404));
        }

        @ExceptionHandler(CategoriaNotFoundException.class)
        public ResponseEntity<ApiResponse<Void>> handleCategoriaNotFound(CategoriaNotFoundException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(ApiResponse.error("CATEGORIA_NOT_FOUND", ex.getMessage(), req.getRequestURI(),
                                                404));
        }

        @ExceptionHandler(ProveedorNotFoundException.class)
        public ResponseEntity<ApiResponse<Void>> handleProveedorNotFound(ProveedorNotFoundException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body(ApiResponse.error("PROVEEDOR_NOT_FOUND", ex.getMessage(), req.getRequestURI(),
                                                404));
        }

        @ExceptionHandler(SKUDuplicadoException.class)
        public ResponseEntity<ApiResponse<Void>> handleSKUDuplicado(SKUDuplicadoException ex, HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(ApiResponse.error("SKU_DUPLICADO", ex.getMessage(), req.getRequestURI(), 409));
        }

        @ExceptionHandler(EstadoTransicionInvalidaException.class)
        public ResponseEntity<ApiResponse<Void>> handleTransicionInvalida(EstadoTransicionInvalidaException ex,
                        HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error("TRANSICION_INVALIDA", ex.getMessage(), req.getRequestURI(),
                                                400));
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<Void>> handleValidation(MethodArgumentNotValidException ex,
                        HttpServletRequest req) {
                String message = ex.getBindingResult().getFieldErrors().stream()
                                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                                .collect(Collectors.joining(", "));
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                .body(ApiResponse.error("VALIDATION_ERROR", message, req.getRequestURI(), 400));
        }

        @ExceptionHandler(Exception.class)
        public ResponseEntity<ApiResponse<Void>> handleGeneric(Exception ex, HttpServletRequest req) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body(ApiResponse.error("INTERNAL_ERROR", ex.getMessage(), req.getRequestURI(), 500));
        }
}
