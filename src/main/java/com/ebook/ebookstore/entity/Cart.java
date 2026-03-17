package com.ebook.ebookstore.entity;

// Specific JPA Imports
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

// Specific Validation Imports
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
/**
 * Entity class representing an item within a User's shopping cart.
 * This class establishes a relationship between a User and a Book, 
 * capturing the quantity of the book intended for purchase.
 */
@Entity
@Table(name = "cart")
public class Cart {

    /**
     * Unique identifier for the cart item entry.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * The User who owns this cart item.
     * Established via a Many-to-One relationship to link multiple items to one user.
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    /**
     * The Book added to the cart.
     * Established via a Many-to-One relationship to link a specific book to the cart entry.
     */
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
    /**
     * The number of copies of the book in the cart.
     * Must be at least 1.
     */
    @NotNull
    @Min(value = 1, message = "Quantity must be at least 1")
    @Column(nullable = false)
    private Integer quantity;
    /**
     * Default constructor required by JPA for entity instantiation.
     */
    public Cart() {}
    /**
     * @return Unique ID of the cart entry.
     */
    // Getters and Setters
    public Long getId() { return id; }
    /**
     * @param id Set the unique ID for the cart entry.
     */
    public void setId(Long id) { this.id = id; }
    /**
     * @return The {@link User} associated with this cart.
     */
    public User getUser() { return user; }
    /**
     * @param user Associate a user with this cart item.
     */
    public void setUser(User user) { this.user = user; }
    /**
     * @return The {@link Book} associated with this cart.
     */
    public Book getBook() { return book; }
    
    /**
     * @param book Associate a book with this cart item.
     */
    public void setBook(Book book) { this.book = book; }
    /**
     * @return The quantity of books in the cart.
     */
    public Integer getQuantity() { return quantity; }
    /**
     * @param quantity Set the quantity (minimum 1).
     */
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}