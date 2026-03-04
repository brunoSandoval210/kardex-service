package com.krdx.reportes.domain.port.out;

import java.time.YearMonth;
import java.util.List;

public interface MovimientoReportesPort {
    List<MovimientoReportData> findByMes(YearMonth mes);
    List<MovimientoReportData> findRecientes(int limit);
}
