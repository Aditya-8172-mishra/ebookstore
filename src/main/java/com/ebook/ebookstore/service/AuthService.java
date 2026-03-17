package com.ebook.ebookstore.service;

import com.ebook.ebookstore.entity.User;
/**
 * Service interface for handling Authentication and User management.
 * Defines the contract for user registration, login, and profile lookup.
 */
public interface AuthService {
	 /**
     * Registers a new user into the system after performing necessary business logic.
     * @param user The user entity containing registration details.
     * @return The registered User object.
     */
    User registerUser(User user);
    /**
     * Retrieves user details based on the provided email address.
     * @param email The unique email address of the user.
     * @return User object if found, otherwise null.
     */
    User getUserByEmail(String email);
    /**
     * Checks if a user already exists in the system with the given email.
     * @param email The email address to verify.
     * @return true if email exists, false otherwise.
     */
    boolean existsByEmail(String email);
    
    /**
     * Authenticates a user based on credentials and generates a secure session token.
     * This method fulfills the PDF requirements for the login functionality.
     * * @param email    The user's registered email.
     * @param password The user's plain-text password.
     * @return A JWT (JSON Web Token) string if authentication is successful.
     * @throws RuntimeException if credentials are invalid.
     */
    String login(String email, String password); 
}