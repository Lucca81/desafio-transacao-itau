package com.br.java10x.desafio_transacao_itau.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("Desafio Itau + java10x")
                                .description("Api de desafio tecnico do itau + java10x")
                                .version("1.0.0"));
    }
}
