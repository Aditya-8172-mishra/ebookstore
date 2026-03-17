package com.ebook.ebookstore.dto;
/**
 * Data Transfer Object for Shopping Cart operations.
 * This class captures the user's request to add books to their cart.
 */
public class CartRequest {
    private Long userId;
    private Long bookId;
    private int quantity;

    // Getters
    public Long getUserId() { return userId; }
    public Long getBookId() { return bookId; }
    public int getQuantity() { return quantity; }

    // Setters
    public void setUserId(Long userId) { this.userId = userId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}