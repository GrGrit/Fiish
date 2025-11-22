package com.example.veebilehekala.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Book Store API")
                        .version("1.0")
                        .description("REST API for Book Store Application")
                        .contact(new Contact()
                                .name("Development Team")
                                .email("dev@bookstore.com")))
                .servers(List.of(
                        new Server().url("http://localhost:8080")
                                .description("Local"),
                        new Server().url("https://api.bookstore.com")
                                .description("Prod")
                ));
    }
}

