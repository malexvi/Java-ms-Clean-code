package com.aline.tcc.config;

import com.aline.tcc.config.filter.AuthenticationFilter;
import com.aline.tcc.config.filter.JWTAuthorizationFilter;
import com.aline.tcc.config.manager.CustomAuthenticationManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Component;

import static com.aline.tcc.constants.PathConstants.LOGIN;
import static com.aline.tcc.constants.PathConstants.USER;
import static org.springframework.security.config.Customizer.withDefaults;

@Component
public class ProjectSecurityConfig {

    private final String[] AUTHENTICATED_PATHS = {/*ACCOUNT, BALANCE, CARDS, LOANS*/};
    private final String[] ALLOWED_PATHS = {LOGIN, USER};

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http,
                                            AuthenticationFilter authenticationFilter) throws Exception {


        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(AbstractHttpConfigurer::disable);

        http.authorizeHttpRequests((request) -> request
                .requestMatchers(AUTHENTICATED_PATHS).authenticated()
                .requestMatchers(ALLOWED_PATHS).permitAll());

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
        // Configuramos explicitamente o authenticationManager na superclasse
        filter.setAuthenticationManager(authenticationManager);
        return filter;
    }

}
