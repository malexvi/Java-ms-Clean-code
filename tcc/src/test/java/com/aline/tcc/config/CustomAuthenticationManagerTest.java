package com.aline.tcc.config;

import com.aline.tcc.config.manager.CustomAuthenticationManager;
import com.aline.tcc.domain.entity.User;
import com.aline.tcc.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.service.user.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class CustomAuthenticationManagerTest {

    @Mock
    private UserService userService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks // Nota - Utilizamos para testar a implementação real ao invés de mockar
    private CustomAuthenticationManager customAuthenticationManager;

    @Test
    void testAuthenticate_whenEmailAndPasswordAreCorrect_shouldReturnAuthentication() {

        User user = User.builder().id(1L).email("email").senha("senha").build();

        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getSenha());

        UsernamePasswordAuthenticationToken output =
                new UsernamePasswordAuthenticationToken("1", user.getSenha());

        when(userService.getUserByEmail(user.getEmail())).thenReturn(user);
        when(passwordEncoder.matches(user.getSenha(), user.getSenha())).thenReturn(true);

        Authentication result = customAuthenticationManager.authenticate(input);

        assertNotNull(result);
        assertEquals(result.getPrincipal(), user.getId());
        assertEquals(result.getCredentials(), user.getSenha());
    }

    @Test
    void testAuthenticate_whenPasswordIsIncorrect_shouldThrowBadCredentialsException() {
        User user = User.builder().id(1L).email("email").senha("senhaCorreta").build();
        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(user.getEmail(), "senhaIncorreta");

        when(userService.getUserByEmail(user.getEmail())).thenReturn(user);
        when(passwordEncoder.matches("senhaIncorreta", user.getSenha())).thenReturn(false);

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }

    @Test
    void testAuthenticate_whenUserNotFound_shouldThrowBadCredentialsException() {
        String email = "emailInexistente";
        UsernamePasswordAuthenticationToken input =
                new UsernamePasswordAuthenticationToken(email, "senhaQualquer");

        when(userService.getUserByEmail(email)).thenThrow(new ResourceNotFoundException("User not found title", "User not found detail"));

        assertThrows(BadCredentialsException.class, () -> {
            customAuthenticationManager.authenticate(input);
        });
    }
}
