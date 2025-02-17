package com.aline.tcc.service.atendente;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.aline.tcc.application.dto.internal.AtendenteRegistrationRequest;
import com.aline.tcc.application.service.atendente.AtendenteServiceImpl;
import com.aline.tcc.config.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.config.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.domain.entity.Atendente;
import com.aline.tcc.domain.repository.AtendenteRepository;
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
    private AtendenteRepository atendenteRepository;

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
        when(atendenteRepository.encontraPorEmail(registrationRequest.getEmail()))
                .thenReturn(Optional.empty());
        when(passwordEncoder.encode(registrationRequest.getPassword())).thenReturn("encodedPassword");
        doNothing().when(atendenteRepository).salvar(any(Atendente.class));

        userService.salvarAtendente(registrationRequest);

        verify(atendenteRepository, times(1)).encontraPorEmail(registrationRequest.getEmail());
        verify(passwordEncoder, times(1)).encode(anyString());
        verify(atendenteRepository, times(1)).salvar(any(Atendente.class));
    }

    @Test
    void salvarAtendente_whenEmailAlreadyExists_shouldThrowEntityAlreadyExistsException() {
        when(atendenteRepository.encontraPorEmail(registrationRequest.getEmail()))
                .thenReturn(Optional.of(atendente));

        assertThrows(EntityAlreadyExistsException.class, () -> userService.salvarAtendente(registrationRequest));

        verify(atendenteRepository, times(1)).encontraPorEmail(registrationRequest.getEmail());
        verify(passwordEncoder, never()).encode(anyString());
        verify(atendenteRepository, never()).salvar(any(Atendente.class));
    }

    @Test
    void getUserByEmail_whenUserExists_shouldReturnUser() {
        when(atendenteRepository.encontraPorEmail(atendente.getEmail())).thenReturn(Optional.of(atendente));

        Atendente foundAtendente = userService.getUserByEmail(atendente.getEmail());

        assertNotNull(foundAtendente);
        assertEquals(atendente.getEmail(), foundAtendente.getEmail());
        verify(atendenteRepository, times(1)).encontraPorEmail(atendente.getEmail());
    }

    @Test
    void getUserByEmail_whenUserDoesNotExist_shouldThrowResourceNotFoundException() {
        when(atendenteRepository.encontraPorEmail(atendente.getEmail())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserByEmail(atendente.getEmail()));

        verify(atendenteRepository, times(1)).encontraPorEmail(atendente.getEmail());
    }
}
