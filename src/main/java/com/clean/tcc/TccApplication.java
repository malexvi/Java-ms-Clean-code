package com.clean.tcc;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
        info =
                @io.swagger.v3.oas.annotations.info.Info(
                        title = "TCC API",
                        version = "1.0",
                        description = "API para o TCC"))
public class TccApplication {

    public static void main(String[] args) {

        SpringApplication.run(TccApplication.class, args);
    }
}
