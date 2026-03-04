package com.krdx.inventario.application.service;

import com.krdx.inventario.application.dto.CrearVarianteCommand;
import com.krdx.inventario.application.dto.VarianteResponse;
import com.krdx.inventario.domain.exception.ProductoNotFoundException;
import com.krdx.inventario.domain.exception.SKUDuplicadoException;
import com.krdx.inventario.domain.model.Variante;
import com.krdx.inventario.domain.port.in.CrearVarianteUseCase;
import com.krdx.inventario.domain.port.out.ObtenerProductoPort;
import com.krdx.inventario.domain.port.out.ObtenerProveedorPort;
import com.krdx.inventario.domain.port.out.VarianteRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CrearVarianteService implements CrearVarianteUseCase {

        private final VarianteRepositoryPort varianteRepo;
        private final ObtenerProductoPort productoPort;
        private final ObtenerProveedorPort proveedorPort;

        public CrearVarianteService(VarianteRepositoryPort varianteRepo,
                        ObtenerProductoPort productoPort,
                        ObtenerProveedorPort proveedorPort) {
                this.varianteRepo = varianteRepo;
                this.productoPort = productoPort;
                this.proveedorPort = proveedorPort;
        }

        @Override
        public VarianteResponse crear(CrearVarianteCommand cmd) {
                // Validar existencia de referencias inter-módulo
                ObtenerProductoPort.ProductoInfo producto = productoPort.findById(cmd.idProducto())
                                .orElseThrow(() -> new ProductoNotFoundException(cmd.idProducto()));

                ObtenerProveedorPort.ProveedorInfo proveedor = proveedorPort.findById(cmd.idProveedor())
                                .orElseThrow(
                                                () -> new com.krdx.inventario.domain.exception.ProveedorNotFoundException(
                                                                cmd.idProveedor()));

                // Construir prefijos para SKU desde nombres
                String prodPrefix = producto.nombre().substring(0, Math.min(6, producto.nombre().length())).replaceAll(
                                "\\s+",
                                "");
                String colPrefix = cmd.idColor().toString().substring(0, 4);
                String talValue = cmd.idTalla().toString().substring(0, 4);
                String provPrefix = proveedor.razonSocial().substring(0, Math.min(6, proveedor.razonSocial().length()))
                                .replaceAll("\\s+", "");

                Variante variante = Variante.crear(
                                cmd.idProducto(), cmd.idColor(), cmd.idTalla(), cmd.idProveedor(),
                                cmd.precioVentaEspecifico(), cmd.stockMinimo(),
                                prodPrefix, colPrefix, talValue, provPrefix);

                if (varianteRepo.existsBySku(variante.getSku())) {
                        throw new SKUDuplicadoException(variante.getSku());
                }

                Variante saved = varianteRepo.save(variante);
                return VarianteResponse.from(saved, producto.precioVentaEstandar());
        }
}
