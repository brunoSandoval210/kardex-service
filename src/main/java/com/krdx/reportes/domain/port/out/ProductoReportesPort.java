package com.krdx.reportes.domain.port.out;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductoReportesPort {
    Optional<ProductoReportData> findById(UUID idProducto);
    List<ProductoReportData> findAllActivos();
}
