package ec.accounts.controller;

import ec.accounts.dto.CuentaPatchRequest;
import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.CuentaResponse;
import ec.accounts.service.CuentaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
@Tag(name = "Cuentas", description = "Gestión de cuentas bancarias")
public class CuentaController {

    private final CuentaService service;

    public CuentaController(CuentaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todas las cuentas")
    public List<CuentaResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{numeroCuenta}")
    @Operation(summary = "Obtiene una cuenta por su número")
    public CuentaResponse findById(@PathVariable String numeroCuenta) {
        return service.findById(numeroCuenta);
    }

    @PostMapping
    @Operation(summary = "Crea una nueva cuenta (valida el cliente en el microservicio de clientes)")
    public ResponseEntity<CuentaResponse> create(@Valid @RequestBody CuentaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{numeroCuenta}")
    @Operation(summary = "Actualiza por completo una cuenta existente")
    public CuentaResponse update(@PathVariable String numeroCuenta, @Valid @RequestBody CuentaRequest request) {
        return service.update(numeroCuenta, request);
    }

    @PatchMapping("/{numeroCuenta}")
    @Operation(summary = "Actualiza parcialmente una cuenta existente")
    public CuentaResponse patch(@PathVariable String numeroCuenta, @RequestBody CuentaPatchRequest request) {
        return service.patch(numeroCuenta, request);
    }

    @DeleteMapping("/{numeroCuenta}")
    @Operation(summary = "Elimina una cuenta")
    public ResponseEntity<Void> delete(@PathVariable String numeroCuenta) {
        service.delete(numeroCuenta);
        return ResponseEntity.noContent().build();
    }
}
