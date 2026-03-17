package com.ebook.ebookstore.repository;

import com.ebook.ebookstore.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUserId(Long userId);

    /**
     * Requirement Fix: Find a specific book in a user's cart.
     * This prevents duplicate rows and helps in updating quantity.
     */
    Cart findByUserIdAndBookId(Long userId, Long bookId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Cart c WHERE c.user.id = :userId")
    void deleteByUserId(Long userId);
}