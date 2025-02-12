package com.aline.tcc.config.manager;

import com.aline.tcc.domain.entity.Usuario;
import com.aline.tcc.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.service.usuario.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CustomAuthenticationManager implements AuthenticationManager {

    /*Como o spring já possui um mecanismo de autenticação ↑ (AuthenticationManager)
     * que processa as requisições POST para /login, não precisamos (poderíamos) definir
     * uma API REST com o /login.
     *   O AuthenticationManager é utilizado pelo Spring para autenticar o usuário mas mp mpssp caso
     * Estamos utilizando uma implementação customizada*/

    private UsuarioService usuarioService;
    ;
    private PasswordEncoder passwordEncoder;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        try {
            Usuario usuario = usuarioService.getUserByEmail(authentication.getName());
            if (!passwordEncoder.matches(authentication.getCredentials().toString(), usuario.getSenha())) {
                throw new BadCredentialsException("Wrong e-mail or password.");
            }
            return new UsernamePasswordAuthenticationToken(usuario.getId(), usuario.getSenha());

        } catch (ResourceNotFoundException ex) {
            throw new BadCredentialsException("User not found", ex);
        }
    }
}
