package ec.clients.service;

import ec.clients.dto.ClientePatchRequest;
import ec.clients.dto.ClienteRequest;
import ec.clients.dto.ClienteResponse;

import java.util.List;

public interface ClienteService {

    List<ClienteResponse> findAll();

    ClienteResponse findById(String clienteId);

    ClienteResponse create(ClienteRequest request);

    ClienteResponse update(String clienteId, ClienteRequest request);

    ClienteResponse patch(String clienteId, ClientePatchRequest request);

    void delete(String clienteId);
}
