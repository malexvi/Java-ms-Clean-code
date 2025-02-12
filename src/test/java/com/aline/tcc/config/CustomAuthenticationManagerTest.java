package com.aline.tcc.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import com.aline.tcc.config.manager.CustomAuthenticationManager;
import com.aline.tcc.domain.entity.Usuario;
import com.aline.tcc.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.service.usuario.UsuarioService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
public class CustomAuthenticationManagerTest {

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks // Nota - Utilizamos para testar a implementação real ao invés de mockar
    private CustomAuthenticationManager customAuthenticationManager;

    @Test
    void testAuthenticate_whenEmailAndPasswordAreCorrect_shouldReturnAuthentication() {

        Usuario usuario = Usuario.builder().id(1L).email("email").senha("senha").build();

        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(usuario.getEmail(), usuario.getSenha());

        UsernamePasswordAuthenticationToken output = new UsernamePasswordAuthenticationToken("1", usuario.getSenha());

        when(usuarioService.getUserByEmail(usuario.getEmail())).thenReturn(usuario);
        when(passwordEncoder.matches(usuario.getSenha(), usuario.getSenha())).thenReturn(true);

        Authentication result = customAuthenticationManager.authenticate(input);

        assertNotNull(result);
        assertEquals(result.getPrincipal(), usuario.getId());
        assertEquals(result.getCredentials(), usuario.getSenha());
    }

    @Test
    void testAuthenticate_whenPasswordIsIncorrect_shouldThrowBadCredentialsException() {
        Usuario usuario =
                Usuario.builder().id(1L).email("email").senha("senhaCorreta").build();
        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(usuario.getEmail(), "senhaIncorreta");

        when(usuarioService.getUserByEmail(usuario.getEmail())).thenReturn(usuario);
        when(passwordEncoder.matches("senhaIncorreta", usuario.getSenha())).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }

    @Test
    void testAuthenticate_whenUserNotFound_shouldThrowBadCredentialsException() {
        String email = "emailInexistente";
        UsernamePasswordAuthenticationToken input = new UsernamePasswordAuthenticationToken(email, "senhaQualquer");

        when(usuarioService.getUserByEmail(email))
                .thenThrow(new ResourceNotFoundException("User not found title", "User not found detail"));

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }
}
