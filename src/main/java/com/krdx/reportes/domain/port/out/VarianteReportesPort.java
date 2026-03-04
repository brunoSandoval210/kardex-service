package com.krdx.reportes.domain.port.out;

import java.util.List;

public interface VarianteReportesPort {
    List<VarianteReportData> findAllActivas();
}
