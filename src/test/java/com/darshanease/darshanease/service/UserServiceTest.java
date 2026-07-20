package com.darshanease.darshanease.service;

import com.darshanease.darshanease.dto.LoginResponse;
import com.darshanease.darshanease.model.User;
import com.darshanease.darshanease.repository.UserRepository;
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
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setUsername("Rahul");
        user.setEmail("rahul@gmail.com");
        user.setPassword("123456");
        user.setRole("USER");
    }

    // ================= Register User =================

    @Test
    void registerUser_ShouldSaveUserSuccessfully() {

        when(passwordEncoder.encode("123456"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.registerUser(user);

        assertNotNull(savedUser);
        assertEquals("rahul@gmail.com", savedUser.getEmail());
        assertEquals("USER", savedUser.getRole());
        assertEquals("encodedPassword", savedUser.getPassword());

        verify(userRepository, times(1)).save(any(User.class));
    }

    // ================= Login Success =================

    @Test
    void loginUser_ShouldReturnSuccess() {

        User existingUser = new User();
        existingUser.setEmail("rahul@gmail.com");
        existingUser.setPassword("encodedPassword");
        existingUser.setRole("USER");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(existingUser));

        when(passwordEncoder.matches("123456", "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken("rahul@gmail.com"))
                .thenReturn("dummy-jwt-token");

        LoginResponse response = userService.loginUser(user);

        assertNotNull(response);
        assertEquals("dummy-jwt-token", response.getToken());
        assertEquals("USER", response.getRole());
    }

    // ================= Wrong Password =================

    @Test
    void loginUser_ShouldThrowInvalidPassword() {

        User existingUser = new User();
        existingUser.setEmail("rahul@gmail.com");
        existingUser.setPassword("encodedPassword");

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.of(existingUser));

        when(passwordEncoder.matches("123456", "encodedPassword"))
                .thenReturn(false);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.loginUser(user)
        );

        assertEquals("Invalid password", exception.getMessage());
    }

    // ================= User Not Found =================

    @Test
    void loginUser_ShouldThrowUserNotFound() {

        when(userRepository.findByEmail("rahul@gmail.com"))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.loginUser(user)
        );

        assertEquals("User not found", exception.getMessage());
    }
}