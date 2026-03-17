package com.ebook.ebookstore.repository;

import com.ebook.ebookstore.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository interface for User entity operations.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * Finds a user by their email address for authentication.
     * @param email The user's email.
     * @return An Optional containing the User if found.
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Checks if a user exists with the given email.
     */
    Boolean existsByEmail(String email);
}