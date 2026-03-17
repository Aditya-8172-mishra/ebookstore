package com.ebook.ebookstore.controller;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ebook.ebookstore.dto.CartRequest;
import com.ebook.ebookstore.service.CartService;

/**
 *Controller for managing the Cart System.
 * Supports adding, updating, removing books and viewing cart contents.
 */
@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    /**
     * POST /api/cart/add
     * Adds a book to the user's cart.
     */
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody CartRequest request) {
        // @RequestBody ensures Postman data maps to our DTO
        cartService.addToCart(request.getUserId(), request.getBookId(), request.getQuantity());
        return ResponseEntity.ok("Book added to cart successfully!");
    }

    /**
     * PUT /api/cart/update
     * Modifies the quantity of a book already in the cart.
     */
    @PutMapping("/update")
    public ResponseEntity<?> updateCartQuantity(@RequestBody CartRequest request) {
        cartService.updateQuantity(request.getUserId(), request.getBookId(), request.getQuantity());
        return ResponseEntity.ok("Cart quantity updated!");
    }

    /**
     * DELETE /api/cart/remove/{bookId}
     * Removes a specific book from the cart for a user.
     */
    @DeleteMapping("/remove/{bookId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long bookId, @RequestParam Long userId) {
        cartService.removeFromCart(userId, bookId);
        return ResponseEntity.ok("Book removed from cart!");
    }

    /**
     * GET /api/cart
     * View all contents of the cart for a specific user.
     */
    @GetMapping
    public ResponseEntity<?> getCart(@RequestParam Long userId) {
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }
}