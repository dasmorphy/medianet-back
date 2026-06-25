package ec.clients.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI clientsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Microservicio de Clientes")
                        .description("API REST para la gestión de Clientes y Personas")
                        .version("v1")
                        .contact(new Contact().name("Medianet - Prueba técnica")));
    }
}
