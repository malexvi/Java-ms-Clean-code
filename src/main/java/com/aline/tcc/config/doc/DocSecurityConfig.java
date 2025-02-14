package com.aline.tcc.config.doc;

import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@ConditionalOnClass(SecurityAutoConfiguration.class)
@Configuration
public class DocSecurityConfig {

    private static final String[] ALLOWED_REQUEST_MATCHERS = {
        "/v3/api-docs", "/v3/api-docs/swagger-config", "/swagger-ui.html", "/swagger-ui/**"
    };

    private static final String SCHEME_NAME = "Bearer Authentication";
    private static final String BEARER_FORMAT = "JWT";
    private static final String SCHEME = "bearer";

    @Bean
    OpenApiCustomizer securityCustomizer() {
        return openApi -> openApi.addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME))
                .components(openApi.getComponents()
                        .addSecuritySchemes(
                                SCHEME_NAME,
                                new SecurityScheme()
                                        .name(SCHEME_NAME)
                                        .type(SecurityScheme.Type.HTTP)
                                        .bearerFormat(BEARER_FORMAT)
                                        .in(SecurityScheme.In.HEADER)
                                        .scheme(SCHEME)));
    }
}
