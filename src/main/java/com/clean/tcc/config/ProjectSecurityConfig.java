package com.clean.tcc.config;

import static com.clean.tcc.config.constants.PathConstants.*;

import com.clean.tcc.config.filter.AuthenticationFilter;
import com.clean.tcc.config.filter.JWTAuthorizationFilter;
import com.clean.tcc.config.manager.CustomAuthenticationManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

@Component
@EnableMethodSecurity
public class ProjectSecurityConfig {

    private final String[] AUTHENTICATED_PATHS = {MESA + "/**", PRATO + "/**", BATCH + "/**", PEDIDO + "/**"};

    private final String[] ALLOWED_PATHS = {LOGIN, ATENDENTE};

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationFilter authenticationFilter)
            throws Exception {

        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(AbstractHttpConfigurer::disable);

        http.authorizeHttpRequests((request) -> request.requestMatchers(AUTH_WHITELIST)
                .permitAll()
                .requestMatchers(ALLOWED_PATHS)
                .permitAll()
                .requestMatchers(AUTHENTICATED_PATHS)
                .authenticated());

        http.formLogin(AbstractHttpConfigurer::disable);

        http.addFilter(authenticationFilter);
        http.addFilterAfter(new JWTAuthorizationFilter(), AuthenticationFilter.class);
        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public AuthenticationFilter authenticationFilter(@Lazy CustomAuthenticationManager authenticationManager) {
        AuthenticationFilter filter = new AuthenticationFilter(authenticationManager);
        filter.setAuthenticationManager(authenticationManager);
        return filter;
    }

    private static final String[] AUTH_WHITELIST = {
        "/api/v1/auth/**", "/v3/api-docs/**", "/v3/api-docs.yaml", "/swagger-ui/**", "/swagger-ui.html"
    };
}
