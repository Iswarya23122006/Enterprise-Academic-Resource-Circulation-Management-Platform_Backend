
package com.klu.authservice.controller;

import com.klu.authservice.model.User;
import com.klu.authservice.service.AuthService;
import com.klu.authservice.util.JwtUtil;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        authService.register(user);

        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = authService.login(
                user.getUsername(),
                user.getPassword()
        );

        return JwtUtil.generateToken(
                existingUser.getUsername(),
                existingUser.getRole()
        );
    }
}
