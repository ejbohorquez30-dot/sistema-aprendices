package com.sena.sistemaaprendices.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiInfo() {
        return new OpenAPI().info(new Info()
                .title("Sistema Integral de Gestión de Aprendices - API REST")
                .version("1.0.0")
                .description("API del prototipo educativo (sin autenticación). Módulos: usuarios, aprendices, instructores, fichas, competencias, evaluaciones y dashboard."));
    }
}
