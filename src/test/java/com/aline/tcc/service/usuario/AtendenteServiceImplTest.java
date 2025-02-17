package com.aline.tcc.service.usuario;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteServiceImpl;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.infrastructure.repository.atendente.JpaUsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class AtendenteServiceImplTest {

    @Mock
    private JpaUsuarioRepository jpaUsuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AtendenteServiceImpl userService;

    private AtendenteRegistrationRequest registrationRequest;
    private Atendente atendente;

    @BeforeEach
    void setUp() {
        registrationRequest = AtendenteRegistrationRequest.builder()
                .email("test@example.com")
                .password("password")
                .build();
        atendente = Atendente.builder()
                .id(1L)
                .email("test@example.com")
                .senha("password")
                .build();
    }

    @Test
    void salvarAtendente() {
        when(jpaUsuarioRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(registrationRequest.getPassword())).thenReturn("encodedPassword");
        when(jpaUsuarioRepository.save(any(Atendente.class))).thenReturn(atendente);

        userService.salvarAtendente(registrationRequest);

        verify(jpaUsuarioRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, times(1)).encode(anyString());
        verify(jpaUsuarioRepository, times(1)).save(any(Atendente.class));
    }

    @Test
    void salvarAtendente_whenEmailAlreadyExists_shouldThrowEntityAlreadyExistsException() {
        when(jpaUsuarioRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.of(atendente));

        assertThrows(EntityAlreadyExistsException.class, () -> userService.salvarAtendente(registrationRequest));

        verify(jpaUsuarioRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, never()).encode(anyString());
        verify(jpaUsuarioRepository, never()).save(any(Atendente.class));
    }

    @Test
    void getUserByEmail_whenUserExists_shouldReturnUser() {
        when(jpaUsuarioRepository.findByEmail(atendente.getEmail())).thenReturn(Optional.of(atendente));

        Atendente foundAtendente = userService.getUserByEmail(atendente.getEmail());

        assertNotNull(foundAtendente);
        assertEquals(atendente.getEmail(), foundAtendente.getEmail());
        verify(jpaUsuarioRepository, times(1)).findByEmail(atendente.getEmail());
    }

    @Test
    void getUserByEmail_whenUserDoesNotExist_shouldThrowResourceNotFoundException() {
        when(jpaUsuarioRepository.findByEmail(atendente.getEmail())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserByEmail(atendente.getEmail()));

        verify(jpaUsuarioRepository, times(1)).findByEmail(atendente.getEmail());
    }
}
