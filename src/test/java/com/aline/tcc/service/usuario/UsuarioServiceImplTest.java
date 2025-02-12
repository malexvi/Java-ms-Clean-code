package com.aline.tcc.service.usuario;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.Usuario;
import com.aline.tcc.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.repository.usuario.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioServiceImpl userService;

    private UserRegistrationRequest registrationRequest;
    private Usuario usuario;

    @BeforeEach
    void setUp() {
        registrationRequest = UserRegistrationRequest.builder()
                .email("test@example.com")
                .password("password")
                .build();
        usuario = Usuario.builder()
                .id(1L)
                .email("test@example.com")
                .senha("password")
                .build();
    }

    @Test
    void registerUser_whenEmailDoesNotExist_shouldSaveUser() {
        when(usuarioRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(registrationRequest.getPassword())).thenReturn("encodedPassword");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        userService.registerUser(registrationRequest);

        verify(usuarioRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, times(1)).encode(anyString());
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    void registerUser_whenEmailAlreadyExists_shouldThrowEntityAlreadyExistsException() {
        when(usuarioRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.of(usuario));

        assertThrows(EntityAlreadyExistsException.class, () -> userService.registerUser(registrationRequest));

        verify(usuarioRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, never()).encode(anyString());
        verify(usuarioRepository, never()).save(any(Usuario.class));
    }

    @Test
    void getUserByEmail_whenUserExists_shouldReturnUser() {
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(Optional.of(usuario));

        Usuario foundUsuario = userService.getUserByEmail(usuario.getEmail());

        assertNotNull(foundUsuario);
        assertEquals(usuario.getEmail(), foundUsuario.getEmail());
        verify(usuarioRepository, times(1)).findByEmail(usuario.getEmail());
    }

    @Test
    void getUserByEmail_whenUserDoesNotExist_shouldThrowResourceNotFoundException() {
        when(usuarioRepository.findByEmail(usuario.getEmail())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserByEmail(usuario.getEmail()));

        verify(usuarioRepository, times(1)).findByEmail(usuario.getEmail());
    }
}
