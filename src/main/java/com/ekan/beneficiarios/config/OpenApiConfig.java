package com.ekan.beneficiarios.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Gestão de beneficiários API")
                        .description("API responsável pelo gerenciamento de informações cadastrais de beneficiários de um plano de saúde")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Ricardo Silva")
                                .email("pricardo.sribeiro@gmail.com")
                                .url("https://www.linkedin.com/in/pricardosribeiro/"))
                        .license(new License()
                                .name("Uso interno"))
                );
    }
}
