package com.ebook.ebookstore.service.impl;

import com.ebook.ebookstore.entity.User;
import com.ebook.ebookstore.repository.UserRepository;
import com.ebook.ebookstore.security.JwtUtils;
import com.ebook.ebookstore.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
/**
 * Service implementation for User Authentication and Authorization.
 * Handles user registration and secure login using JWT.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    /**
     * Dependency Injection for repository, security, and utility components.
     */
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }
    /**
     * Register a new user with encrypted password.
     * Ensures passwords are not stored in plain text.
     */
    @Override
    public User registerUser(User user) {
    	  // Encrypting password before saving to Database (Security Best Practice)
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // Setting default role to ensure access control 
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }
        return userRepository.save(user);
    }
    /**
     * Authenticate user and generate a session token.
     * Matches passwords and creates a JWT containing the user's role.
     */
    @Override
    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // Comparing plain-text password with hashed password
        if (passwordEncoder.matches(password, user.getPassword())) {
        	// Generating JWT with role to support (RBAC)
            return jwtUtils.generateTokenFromUsername(user.getEmail(), user.getRole());
        } else {
            throw new RuntimeException("Invalid Credentials");
        }
    }
    /**
     * Utility method to check if an email already exists in the system.
     */
    @Override
    public boolean existsByEmail(String email) {
        return userRepository.findByEmail(email).isPresent();
    }
    /**
     *  Fetches user details by email for identity verification.
     */
    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}