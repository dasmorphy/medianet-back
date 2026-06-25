package ec.accounts.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI accountsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Microservicio de Cuentas")
                        .description("API REST para Cuentas, Movimientos y Reportes (Estado de Cuenta)")
                        .version("v1")
                        .contact(new Contact().name("Medianet - Prueba técnica")));
    }
}
