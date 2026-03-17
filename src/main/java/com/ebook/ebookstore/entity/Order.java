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

import java.math.BigDecimal;
// Date aur Time ke liye imports
import java.time.LocalDateTime;
import java.time.LocalDateTime;
/**
 * Entity class representing a customer Order in the bookstore system.
 * This class stores order details including the associated user, 
 * total transaction amount, status, and the timestamp of purchase.
 */
@Entity
@Table(name = "orders") 
public class Order {
	 /**
     * Unique identifier for the Order record.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relationship mapping to the User who placed the order.
     * Established via a Many-to-One relationship.
     */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    /**
     * Total monetary value of the order.
     */
    @Column(nullable = false)
    private java.math.BigDecimal totalAmount;
    /**
     * Current state of the order (e.g., "CONFIRMED", "PENDING", "SHIPPED").
     */
    @Column(nullable = false)
    private String status; 
    /**
     * Date and time when the order was successfully placed.
     */
    @Column(nullable = false)
    private LocalDateTime orderDate;

    // Default Constructor
    public Order() {
    }

    // Parametrized Constructor
    /**
     * Parameterized constructor for creating new Order instances.
     * * @param user        The customer placing the order.
     * @param totalAmount Total cost of books in the order.
     * @param status      Initial status of the order.
     * @param orderDate   Timestamp of the transaction.
     */
    public Order(User user, java.math.BigDecimal totalAmount, String status, LocalDateTime orderDate) {
        this.user = user;
        this.totalAmount = totalAmount;
        this.status = status;
        this.orderDate = orderDate;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public java.math.BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(java.math.BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
}