package com.ebook.ebookstore.service.impl;

import com.ebook.ebookstore.entity.Cart;
import com.ebook.ebookstore.entity.Book;
import com.ebook.ebookstore.entity.User;
import com.ebook.ebookstore.repository.CartRepository;
import com.ebook.ebookstore.repository.BookRepository;
import com.ebook.ebookstore.repository.UserRepository;
import com.ebook.ebookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
/**
 * Service implementation for Managing the Shopping Cart.
 * This service handles adding, updating, and clearing items before order placement.
 */
@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;
    /**
     *  Add items to cart.
     * Logic: If book already exists for user, increment quantity. Otherwise, create new entry.
     */
    @Override
    @Transactional
    public void addToCart(Long userId, Long bookId, Integer quantity) {
        // Check if item already exists in cart for this user
        Cart existingCart = cartRepository.findByUserIdAndBookId(userId, bookId);

        if (existingCart != null) {
        	 // Updating quantity if item already exists
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            cartRepository.save(existingCart);
        } else {
        	  // Adding new item to cart
            Cart cart = new Cart();
            // mendatory to set the entity for user and book
            User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
            Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
            
            cart.setUser(user);
            cart.setBook(book);
            cart.setQuantity(quantity);
            cartRepository.save(cart);
        }
    }
    /**
     * Update item quantity in the cart.
     * Logic: If quantity is set to 0 or less, remove the item.
     */
    @Override
    @Transactional
    public void updateQuantity(Long userId, Long bookId, Integer quantity) {
        Cart cart = cartRepository.findByUserIdAndBookId(userId, bookId);
        if (cart != null) {
            if (quantity <= 0) {
                cartRepository.delete(cart);
            } else {
                cart.setQuantity(quantity);
                cartRepository.save(cart);
            }
        }
    }
    /**
     * Remove a specific item from the user's cart.
     */
    @Override
    @Transactional
    public void removeFromCart(Long userId, Long bookId) {
        Cart cart = cartRepository.findByUserIdAndBookId(userId, bookId);
        if (cart != null) {
            cartRepository.delete(cart);
        }
    }
    /**
     * Retrieve all cart items for a specific user.
     */
    @Override
    public List<Cart> getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }
    /**
     * Clear the entire cart after successful order placement.
     */
    @Override
    public void clearCart(Long userId) {
        cartRepository.deleteByUserId(userId);
    }

    /**
     * Support method for legacy cart object persistence.
     */
    @Override
    public Cart addToCart(Cart cart) {
        return cartRepository.save(cart);
    }
}