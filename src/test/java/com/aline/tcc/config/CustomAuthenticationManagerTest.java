package com.aline.tcc.config;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import com.aline.tcc.application.service.atendente.AtendenteService;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.config.manager.CustomAuthenticationManager;
import com.aline.tcc.domain.entity.Atendente;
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
    private AtendenteService atendenteService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks // Nota - Utilizamos para testar a implementação real ao invés de mockar
    private CustomAuthenticationManager customAuthenticationManager;

    @Test
    void testAuthenticate_whenEmailAndPasswordAreCorrect_shouldReturnAuthentication() {

        Atendente atendente =
                Atendente.builder().id(1L).email("email").senha("senha").build();

        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(atendente.getEmail(), atendente.getSenha());

        UsernamePasswordAuthenticationToken output = new UsernamePasswordAuthenticationToken("1", atendente.getSenha());

        when(atendenteService.getUserByEmail(atendente.getEmail())).thenReturn(atendente);
        when(passwordEncoder.matches(atendente.getSenha(), atendente.getSenha()))
                .thenReturn(true);

        Authentication result = customAuthenticationManager.authenticate(input);

        assertNotNull(result);
        assertEquals(result.getPrincipal(), atendente.getId());
        assertEquals(result.getCredentials(), atendente.getSenha());
    }

    @Test
    void testAuthenticate_whenPasswordIsIncorrect_shouldThrowBadCredentialsException() {
        Atendente atendente =
                Atendente.builder().id(1L).email("email").senha("senhaCorreta").build();
        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(atendente.getEmail(), "senhaIncorreta");

        when(atendenteService.getUserByEmail(atendente.getEmail())).thenReturn(atendente);
        when(passwordEncoder.matches("senhaIncorreta", atendente.getSenha())).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }

    @Test
    void testAuthenticate_whenUserNotFound_shouldThrowBadCredentialsException() {
        String email = "emailInexistente";
        UsernamePasswordAuthenticationToken input = new UsernamePasswordAuthenticationToken(email, "senhaQualquer");

        when(atendenteService.getUserByEmail(email))
                .thenThrow(new ResourceNotFoundException("User not found title", "User not found detail"));

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }
}
