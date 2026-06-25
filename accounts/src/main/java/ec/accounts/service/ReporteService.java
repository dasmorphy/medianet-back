package ec.accounts.service;

import ec.accounts.dto.ReporteResponse;

import java.time.LocalDate;
import java.util.List;

public interface ReporteService {

    /**
     * Estado de cuenta de un cliente en un rango de fechas (F4).
     */
    List<ReporteResponse> generarReporte(String clienteId, LocalDate desde, LocalDate hasta);
}
