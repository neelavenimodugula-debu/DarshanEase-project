package com.darshanease.darshanease.service;

import com.darshanease.darshanease.model.Admin;
import com.darshanease.darshanease.repository.AdminRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private static final Logger logger =
            LoggerFactory.getLogger(AdminService.class);

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AdminService(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // ================= Register Admin =================

    public String register(Admin admin) {

        logger.info("Admin registration request received for email: {}", admin.getEmail());

        if (adminRepository.findByEmail(admin.getEmail()).isPresent()) {

            logger.warn("Admin already exists: {}", admin.getEmail());

            return "Admin already exists!";
        }

        admin.setPassword(passwordEncoder.encode(admin.getPassword()));

        adminRepository.save(admin);

        logger.info("Admin registered successfully: {}", admin.getEmail());

        return "Admin Registered Successfully";
    }

    // ================= Login Admin =================

    public String login(Admin admin) {

        logger.info("Admin login request received for email: {}", admin.getEmail());

        Admin existingAdmin = adminRepository
                .findByEmail(admin.getEmail())
                .orElse(null);

        if (existingAdmin == null) {

            logger.warn("Admin not found: {}", admin.getEmail());

            return "Admin not found";
        }

        if (!passwordEncoder.matches(
                admin.getPassword(),
                existingAdmin.getPassword())) {

            logger.warn("Invalid password for admin: {}", admin.getEmail());

            return "Invalid Password";
        }

        logger.info("Admin logged in successfully: {}", admin.getEmail());

        return jwtService.generateToken(existingAdmin.getEmail());
    }
}