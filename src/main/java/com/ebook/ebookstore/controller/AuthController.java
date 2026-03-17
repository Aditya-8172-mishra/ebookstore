package com.ebook.ebookstore.controller;

import com.ebook.ebookstore.entity.User;
import com.ebook.ebookstore.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Updated AuthController to handle role-based token generation.
 * This will ensure that ADMIN users get a token that bypasses the 403 error.
 */
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Requirement: POST /api/auth/register
     */
    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (authService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().body("Error: Email is already taken!");
        }
      
        authService.registerUser(user);
        return ResponseEntity.ok("User registered successfully!");
    }

    /**
     * Requirement: POST /api/auth/login
     * Now returning a token that contains the user's role.
     */
    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        try {
            String email = loginData.get("email");
            String password = loginData.get("password");
            
           
            String token = authService.login(email, password);
            
            return ResponseEntity.ok(Map.of(
                "token", token,
                "message", "Login successful!"
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    /**
     * Requirement: GET /api/users/me - Profile endpoint
     */
    @GetMapping("/users/me")
    public ResponseEntity<User> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String email = authentication.getName();
        User user = authService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }
}