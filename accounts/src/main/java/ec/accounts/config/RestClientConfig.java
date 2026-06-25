package ec.accounts.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configura el {@link RestClient} usado para comunicarse con el microservicio de clientes.
 * La URL base es configurable mediante la propiedad {@code clients.service.url}.
 */
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient clientsRestClient(@Value("${clients.service.url}") String clientsServiceUrl) {
        return RestClient.builder()
                .baseUrl(clientsServiceUrl)
                .build();
    }
}
