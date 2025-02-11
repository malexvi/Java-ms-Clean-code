package com.aline.tcc.service;

import com.aline.tcc.domain.dto.internal.UserRegistrationRequest;
import com.aline.tcc.domain.entity.User;
import com.aline.tcc.exception.exeptions.EntityAlreadyExistsException;
import com.aline.tcc.exception.exeptions.ResourceNotFoundException;
import com.aline.tcc.repository.user.UserRepository;
import com.aline.tcc.service.user.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private UserRegistrationRequest registrationRequest;
    private User user;

    @BeforeEach
    void setUp() {
        registrationRequest = UserRegistrationRequest.builder().email("test@example.com").password("password").build();
        user = User.builder().id(1L).email("test@example.com").senha("password").build();
    }

    @Test
    void registerUser_whenEmailDoesNotExist_shouldSaveUser() {
        when(userRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(registrationRequest.getPassword())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        userService.registerUser(registrationRequest);

        verify(userRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, times(1)).encode(anyString());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void registerUser_whenEmailAlreadyExists_shouldThrowEntityAlreadyExistsException() {
        when(userRepository.findByEmail(registrationRequest.getEmail())).thenReturn(Optional.of(user));

        assertThrows(EntityAlreadyExistsException.class, () -> {
            userService.registerUser(registrationRequest);
        });

        verify(userRepository, times(1)).findByEmail(registrationRequest.getEmail());
        verify(passwordEncoder, never()).encode(anyString());
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void getUserByEmail_whenUserExists_shouldReturnUser() {
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));

        User foundUser = userService.getUserByEmail(user.getEmail());

        assertNotNull(foundUser);
        assertEquals(user.getEmail(), foundUser.getEmail());
        verify(userRepository, times(1)).findByEmail(user.getEmail());
    }

    @Test
    void getUserByEmail_whenUserDoesNotExist_shouldThrowResourceNotFoundException() {
        when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            userService.getUserByEmail(user.getEmail());
        });

        verify(userRepository, times(1)).findByEmail(user.getEmail());
    }
}
