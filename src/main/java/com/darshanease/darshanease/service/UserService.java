package com.darshanease.darshanease.service;

import com.darshanease.darshanease.dto.LoginResponse;
import com.darshanease.darshanease.model.User;
import com.darshanease.darshanease.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private static final Logger logger =
            LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // ================= Register User =================

    public User registerUser(User user) {

        logger.info("Register request received for email: {}", user.getEmail());

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");

        User savedUser = userRepository.save(user);

        logger.info("User registered successfully: {}", savedUser.getEmail());

        return savedUser;
    }

    // ================= Find User By Email =================

    public User findByEmail(String email) {

        logger.info("Searching user with email: {}", email);

        return userRepository.findByEmail(email).orElse(null);
    }

    // ================= Login User =================

    public LoginResponse loginUser(User user) {

        logger.info("Login request received for email: {}", user.getEmail());

        Optional<User> optionalUser =
                userRepository.findByEmail(user.getEmail());

        if (optionalUser.isEmpty()) {

            logger.warn("User not found: {}", user.getEmail());

            throw new RuntimeException("User not found");
        }

        User existingUser = optionalUser.get();

        if (!passwordEncoder.matches(
                user.getPassword(),
                existingUser.getPassword())) {

            logger.warn("Invalid password for user: {}", user.getEmail());

            // IMPORTANT: matches your test exactly
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(existingUser.getEmail());

        logger.info("User logged in successfully: {}", user.getEmail());

        return new LoginResponse(
                token,
                existingUser.getId(),
                existingUser.getUsername(),
                existingUser.getRole()
        );
    }
}