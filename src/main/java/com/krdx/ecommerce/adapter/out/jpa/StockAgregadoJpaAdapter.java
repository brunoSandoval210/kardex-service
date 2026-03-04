package com.krdx.ecommerce.adapter.out.jpa;

import com.krdx.ecommerce.domain.port.out.StockAgregadoRepositoryPort;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Component
public class StockAgregadoJpaAdapter implements StockAgregadoRepositoryPort {

    private final EntityManager em;

    public StockAgregadoJpaAdapter(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<StockAgregadoProjection> findStockPublicoPorProducto(UUID idProducto) {
        String sql = """
                SELECT
                    v.id_producto,
                    v.id_color,
                    v.id_talla,
                    SUM(v.stock_disponible) AS stock_total,
                    COALESCE(MIN(v.precio_venta_especifico), 0) AS precio_efectivo
                FROM variantes v
                WHERE v.id_producto = :idProducto AND v.activo = true
                GROUP BY v.id_producto, v.id_color, v.id_talla
                """;

        @SuppressWarnings("unchecked")
        List<Object[]> rows = em.createNativeQuery(sql)
                .setParameter("idProducto", idProducto)
                .getResultList();

        return rows.stream().map(row -> new StockAgregadoProjection(
                ((java.util.UUID) row[0]),
                ((java.util.UUID) row[1]),
                ((java.util.UUID) row[2]),
                ((Number) row[3]).intValue(),
                row[4] != null ? new BigDecimal(row[4].toString()) : BigDecimal.ZERO)).toList();
    }
}
