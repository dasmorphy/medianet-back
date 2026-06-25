package ec.accounts.client;

import ec.accounts.dto.ClienteDto;
import ec.accounts.exception.ClienteServiceException;
import ec.accounts.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

/**
 * Cliente HTTP hacia el microservicio de clientes. Permite validar la existencia
 * y obtener los datos de un cliente desde el microservicio de cuentas.
 */
@Component
public class ClienteClient {

    private final RestClient restClient;

    public ClienteClient(RestClient clientsRestClient) {
        this.restClient = clientsRestClient;
    }

    /**
     * Obtiene un cliente por su id. Lanza {@link ResourceNotFoundException} si no existe
     * y {@link ClienteServiceException} si el microservicio de clientes no responde.
     */
    public ClienteDto getCliente(String clienteId) {
        try {
            return restClient.get()
                    .uri("/clientes/{clienteId}", clienteId)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        throw new ResourceNotFoundException("No existe el cliente con id " + clienteId);
                    })
                    .body(ClienteDto.class);
        } catch (ResourceNotFoundException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new ClienteServiceException(
                    "No se pudo contactar al microservicio de clientes: " + ex.getMessage());
        }
    }
}
