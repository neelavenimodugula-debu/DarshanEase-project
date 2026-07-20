package com.darshanease.darshanease.controller;

import com.darshanease.darshanease.dto.LoginResponse;
import com.darshanease.darshanease.model.User;
import com.darshanease.darshanease.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(
        name = "User APIs",
        description = "User Registration and Login APIs"
)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ================= Register User =================

    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public User registerUser(@Valid @RequestBody User user) {

        user.setRole("USER");

        return userService.registerUser(user);
    }

    // ================= Login User =================

    @Operation(summary = "Login user")
    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody User user) {

        return userService.loginUser(user);
    }
}