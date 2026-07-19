package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Admin;
import com.darshanease.darshanease.repository.AdminRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminServiceTest {

    @Mock
    private AdminRepository adminRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AdminService adminService;

    private Admin admin;

    @BeforeEach
    void setUp() {

        admin = new Admin();
        admin.setUsername("Admin");
        admin.setEmail("admin@gmail.com");
        admin.setPassword("123456");
    }

    // ================= Register Success =================

    @Test
    void register_ShouldRegisterAdminSuccessfully() {

        when(adminRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.empty());

        when(passwordEncoder.encode("123456"))
                .thenReturn("encodedPassword");

        when(adminRepository.save(any(Admin.class)))
                .thenReturn(admin);

        String result = adminService.register(admin);

        assertEquals("Admin Registered Successfully", result);

        verify(adminRepository, times(1)).save(any(Admin.class));
    }

    // ================= Duplicate Admin =================

    @Test
    void register_ShouldReturnAlreadyExists() {

        when(adminRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.of(admin));

        String result = adminService.register(admin);

        assertEquals("Admin already exists!", result);

        verify(adminRepository, never()).save(any(Admin.class));
    }

    // ================= Login Success =================

    @Test
    void login_ShouldReturnJwtToken() {

        Admin existingAdmin = new Admin();
        existingAdmin.setEmail("admin@gmail.com");
        existingAdmin.setPassword("encodedPassword");

        when(adminRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.of(existingAdmin));

        when(passwordEncoder.matches("123456", "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken("admin@gmail.com"))
                .thenReturn("sample-jwt-token");

        String result = adminService.login(admin);

        assertEquals("sample-jwt-token", result);
    }

    // ================= Invalid Password =================

    @Test
    void login_ShouldReturnInvalidPassword() {

        Admin existingAdmin = new Admin();
        existingAdmin.setEmail("admin@gmail.com");
        existingAdmin.setPassword("encodedPassword");

        when(adminRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.of(existingAdmin));

        when(passwordEncoder.matches("123456", "encodedPassword"))
                .thenReturn(false);

        String result = adminService.login(admin);

        assertEquals("Invalid Password", result);
    }

    // ================= Admin Not Found =================

    @Test
    void login_ShouldReturnAdminNotFound() {

        when(adminRepository.findByEmail("admin@gmail.com"))
                .thenReturn(Optional.empty());

        String result = adminService.login(admin);

        assertEquals("Admin not found", result);
    }
}