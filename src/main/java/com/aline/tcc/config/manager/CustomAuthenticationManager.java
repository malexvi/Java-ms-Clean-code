package com.aline.tcc.config.manager;

import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.Atendente;
import java.util.Collection;
import java.util.Collections;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CustomAuthenticationManager implements AuthenticationManager {

    private AtendenteService atendenteService;
    private PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        try {
            Atendente atendente = atendenteService.getUserByEmail(authentication.getName());
            if (!passwordEncoder.matches(authentication.getCredentials().toString(), atendente.getSenha())) {
                throw new BadCredentialsException("Wrong e-mail or password.");
            }

            String role = atendente.isAdmin() ? "ROLE_ADMIN" : "ROLE_USER";
            Collection<? extends GrantedAuthority> authorities =
                    Collections.singletonList(new SimpleGrantedAuthority(role));

            return new UsernamePasswordAuthenticationToken(atendente.getId(), atendente.getSenha(), authorities);

        } catch (ResourceNotFoundException ex) {
            throw new BadCredentialsException("User not found", ex);
        }
    }
}
