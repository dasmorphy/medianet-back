package ec.clients.controller;

import ec.clients.dto.ClientePatchRequest;
import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;
import ec.clients.service.ClienteService;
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
@RequestMapping("/clientes")
@Tag(name = "Clientes", description = "Gestión de clientes del banco")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lista todos los clientes")
    public List<ClienteResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{clienteId}")
    @Operation(summary = "Obtiene un cliente por su id")
    public ClienteResponse findById(@PathVariable String clienteId) {
        return service.findById(clienteId);
    }

    @PostMapping
    @Operation(summary = "Crea un nuevo cliente")
    public ResponseEntity<ClienteResponse> create(@Valid @RequestBody ClienteRequest request) {
        ClienteResponse created = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{clienteId}")
    @Operation(summary = "Actualiza por completo un cliente existente")
    public ClienteResponse update(@PathVariable String clienteId, @Valid @RequestBody ClienteRequest request) {
        return service.update(clienteId, request);
    }

    @PatchMapping("/{clienteId}")
    @Operation(summary = "Actualiza parcialmente un cliente existente")
    public ClienteResponse patch(@PathVariable String clienteId, @RequestBody ClientePatchRequest request) {
        return service.patch(clienteId, request);
    }

    @DeleteMapping("/{clienteId}")
    @Operation(summary = "Elimina un cliente")
    public ResponseEntity<Void> delete(@PathVariable String clienteId) {
        service.delete(clienteId);
        return ResponseEntity.noContent().build();
    }
}
