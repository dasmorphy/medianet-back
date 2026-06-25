package ec.accounts.controller;

import ec.accounts.dto.ReporteResponse;
import ec.accounts.service.ReporteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * F4 - Reporte de Estado de Cuenta de un cliente en un rango de fechas.
 * Ejemplo: GET /reportes?cliente=CLI-001&fechaInicio=2026-01-01&fechaFin=2026-06-24
 */
@RestController
@RequestMapping("/reportes")
@Tag(name = "Reportes", description = "Estado de cuenta por cliente y rango de fechas")
public class ReporteController {

    private final ReporteService service;

    public ReporteController(ReporteService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Genera el estado de cuenta de un cliente en un rango de fechas")
    public List<ReporteResponse> reporte(
            @Parameter(description = "Id del cliente", example = "CLI-001")
            @RequestParam("cliente") String cliente,
            @Parameter(description = "Fecha inicial del rango (yyyy-MM-dd)", example = "2026-01-01")
            @RequestParam("fechaInicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @Parameter(description = "Fecha final del rango (yyyy-MM-dd)", example = "2026-06-24")
            @RequestParam("fechaFin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return service.generarReporte(cliente, fechaInicio, fechaFin);
    }
}
