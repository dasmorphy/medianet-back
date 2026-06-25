package ec.clients.service;

import ec.clients.dto.ClientePatchRequest;
import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;
import ec.clients.entity.Cliente;
import ec.clients.exception.DuplicateResourceException;
import ec.clients.exception.ResourceNotFoundException;
import ec.clients.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;

    public ClienteServiceImpl(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponse> findAll() {
        return repository.findAll().stream()
                .map(ClienteMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponse findById(String clienteId) {
        return ClienteMapper.toResponse(getOrThrow(clienteId));
    }

    @Override
    public ClienteResponse create(ClienteRequest request) {
        if (repository.existsById(request.getClienteId())) {
            throw new DuplicateResourceException("Ya existe un cliente con id " + request.getClienteId());
        }
        if (repository.existsByIdentificacion(request.getIdentificacion())) {
            throw new DuplicateResourceException("Ya existe un cliente con identificacion " + request.getIdentificacion());
        }
        Cliente saved = repository.save(ClienteMapper.toEntity(request));
        return ClienteMapper.toResponse(saved);
    }

    @Override
    public ClienteResponse update(String clienteId, ClienteRequest request) {
        Cliente cliente = getOrThrow(clienteId);
        cliente.setNombre(request.getNombre());
        cliente.setGenero(request.getGenero());
        cliente.setEdad(request.getEdad());
        cliente.setIdentificacion(request.getIdentificacion());
        cliente.setDireccion(request.getDireccion());
        cliente.setTelefono(request.getTelefono());
        cliente.setPassword(request.getPassword());
        cliente.setEstado(request.getEstado());
        return ClienteMapper.toResponse(repository.save(cliente));
    }

    @Override
    public ClienteResponse patch(String clienteId, ClientePatchRequest request) {
        Cliente cliente = getOrThrow(clienteId);
        if (request.getNombre() != null) cliente.setNombre(request.getNombre());
        if (request.getGenero() != null) cliente.setGenero(request.getGenero());
        if (request.getEdad() != null) cliente.setEdad(request.getEdad());
        if (request.getIdentificacion() != null) cliente.setIdentificacion(request.getIdentificacion());
        if (request.getDireccion() != null) cliente.setDireccion(request.getDireccion());
        if (request.getTelefono() != null) cliente.setTelefono(request.getTelefono());
        if (request.getPassword() != null) cliente.setPassword(request.getPassword());
        if (request.getEstado() != null) cliente.setEstado(request.getEstado());
        return ClienteMapper.toResponse(repository.save(cliente));
    }

    @Override
    public void delete(String clienteId) {
        Cliente cliente = getOrThrow(clienteId);
        repository.delete(cliente);
    }

    private Cliente getOrThrow(String clienteId) {
        return repository.findById(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el cliente con id " + clienteId));
    }
}
