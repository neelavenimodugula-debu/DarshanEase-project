package com.darshanease.darshanease.service;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    @Test
    void shouldGenerateAndValidateToken() {
        JwtService jwtService = new JwtService();
        String token = jwtService.generateToken("user@example.com");

        assertThat(jwtService.extractUsername(token)).isEqualTo("user@example.com");

        UserDetails userDetails = User.withUsername("user@example.com")
                .password("password")
                .authorities("ROLE_USER")
                .build();

        assertThat(jwtService.validateToken(token, userDetails)).isTrue();
    }
}
