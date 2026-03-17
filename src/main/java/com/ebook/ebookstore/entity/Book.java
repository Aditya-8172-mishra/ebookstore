package com.ebook.ebookstore.entity;

// Specific JPA Imports
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

// Specific Validation Imports
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

/**
 * Entity class representing a Book in the bookstore system.
 * This class maps to the 'books' table and includes validations for 
 * price, stock levels, and mandatory fields.
 * * @author Rahul Kumar
 * @version 1.0
 */
@Entity
@Table(name = "books")
public class Book {
	/**
     * Unique identifier for the Book.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    /**
     * Title of the book. Cannot be blank.
     */
    @NotBlank(message = "Book title cannot be empty")
    @Column(nullable = false)
    private String title;
    /**
     * Author of the book. Required field.
     */
    @NotBlank(message = "Author name is required")
    @Column(nullable = false)
    private String author;
    /**
     * Price of the book. Must be a positive decimal value.
     */
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
    @Column(nullable = false)
    private BigDecimal price;
    /**
     * Number of copies available in stock. Cannot be negative.
     */
    @NotNull(message = "Stock level is required")
    @Min(value = 0, message = "Stock cannot be negative")
    @Column(nullable = false)
    private Integer stock;
    /**
     * Genre or category of the book (e.g., Tech, Fiction).
     */
    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;
    /**
     * Score representing the popularity of the book based on user interactions.
     */
    @Column(name = "popularity_score")
    private Integer popularityScore = 0;
    /**
     * Default constructor required by JPA.
     */
    // Default Constructor
    public Book() {}
    /**
     * @return Unique ID of the book.
     */
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    /**
     * @return Title of the book.
     */
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    /**
     * @return Author of the book.
     */
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    /**
     * @return Price as a BigDecimal for high precision.
     */
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    /**
     * @return Current stock level.
     */
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    /**
     * @return Category of the book.
     */
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    /**
     * @return Current popularity score.
     */
    public Integer getPopularityScore() { return popularityScore; }
    public void setPopularityScore(Integer popularityScore) { this.popularityScore = popularityScore; }
}