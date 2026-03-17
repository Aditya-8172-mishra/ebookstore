package com.ebook.ebookstore.entity;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
/**
 * Entity class representing a User in the E-Book Store system.
 * This class maps to the "users" table in the database and handles 
 * authentication and authorization details.
 */
@Entity
@Table(name = "users")
public class User {
	  /** * Unique identifier for the User. 
     * Primary key with auto-increment strategy.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /** * Full name of the user. 
    * Field is mandatory.
    */
    @NotBlank(message = "Name is required")
    @Column(nullable = false)
    private String name;
    /** * Unique email address used for login and notifications. 
     * Must follow a valid email format and be unique in the database.
     */
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)
    private String email;
    /** * Encrypted password for user authentication. 
     * Minimum length requirement: 6 characters.
     */
    @NotBlank(message = "Password cannot be empty")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(nullable = false)
    private String password;
    /** * Defines the authorization level of the user.
     * Common values: ROLE_ADMIN, ROLE_CUSTOMER.
     */
    @NotBlank(message = "Role is required")
    @Column(nullable = false)
    private String role; // Values: ROLE_ADMIN, ROLE_CUSTOMER
    /**
     * Default constructor required by JPA/Hibernate for entity instantiation.
     */
    // Default Constructor 
    public User() {}

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}