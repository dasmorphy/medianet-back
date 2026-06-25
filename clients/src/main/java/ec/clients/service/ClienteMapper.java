package ec.clients.service;

import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;
import ec.clients.entity.Cliente;

/**
 * Conversión entre la entidad {@link Cliente} y sus DTOs.
 */
public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static Cliente toEntity(ClienteRequest req) {
        Cliente cliente = new Cliente();
        cliente.setClienteId(req.getClienteId());
        cliente.setNombre(req.getNombre());
        cliente.setGenero(req.getGenero());
        cliente.setEdad(req.getEdad());
        cliente.setIdentificacion(req.getIdentificacion());
        cliente.setDireccion(req.getDireccion());
        cliente.setTelefono(req.getTelefono());
        cliente.setPassword(req.getPassword());
        cliente.setEstado(req.getEstado());
        return cliente;
    }

    public static ClienteResponse toResponse(Cliente cliente) {
        return ClienteResponse.builder()
                .clienteId(cliente.getClienteId())
                .nombre(cliente.getNombre())
                .genero(cliente.getGenero())
                .edad(cliente.getEdad())
                .identificacion(cliente.getIdentificacion())
                .direccion(cliente.getDireccion())
                .telefono(cliente.getTelefono())
                .estado(cliente.getEstado())
                .build();
    }
}
