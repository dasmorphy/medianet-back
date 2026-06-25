package ec.accounts.controller;

import ec.accounts.dto.MovimientoRequest;
import ec.accounts.dto.MovimientoResponse;
import ec.accounts.service.MovimientoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Registro histórico de movimientos. Por integridad del saldo, los movimientos
 * no se modifican (no se exponen PUT/PATCH): se crean y se consultan; corregir
 * un movimiento se hace registrando un movimiento compensatorio.
 */
@RestController
@RequestMapping("/movimientos")
@Tag(name = "Movimientos", description = "Registro histórico de movimientos de cuentas")
public class MovimientoController {

    private final MovimientoService service;

    public MovimientoController(MovimientoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos los movimientos")
    public List<MovimientoResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtiene un movimiento por su id")
    public MovimientoResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @Operation(summary = "Registra un movimiento (valida el saldo disponible - F3)")
    public ResponseEntity<MovimientoResponse> create(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un movimiento del registro histórico")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
