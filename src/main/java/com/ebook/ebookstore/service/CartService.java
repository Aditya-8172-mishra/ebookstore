package com.ebook.ebookstore.service;

import com.ebook.ebookstore.entity.Cart;
import java.util.List;

public interface CartService {
    // Add to cart using User and Book IDs
    void addToCart(Long userId, Long bookId, Integer quantity);
    
    // Update quantity using User and Book IDs
    void updateQuantity(Long userId, Long bookId, Integer quantity);
    
    // Remove specific book for a user
    void removeFromCart(Long userId, Long bookId);
    
    // View cart
    List<Cart> getCartByUserId(Long userId);
    
    void clearCart(Long userId);
    
    // old method
    Cart addToCart(Cart cart); 
}