package com.ebook.ebookstore.service.impl;

import com.ebook.ebookstore.entity.*;
import com.ebook.ebookstore.repository.*;
import com.ebook.ebookstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
/**
 * Service Implementation for managing Orders and Inventory.
 * Handles the core business logic for the E-Book Store.
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private CartRepository cartRepository;
    @Autowired private BookRepository bookRepository;
    @Autowired private UserRepository userRepository;
    /**
     * Places a new order for a user.
     * <p>
     * This method performs three critical steps:
     * 1. Validates user and cart contents.
     * 2. Checks and deducts book inventory (Stock Management).
     * 3. Calculates total amount using BigDecimal for precision.
     * 4. Clears the cart upon successful order placement (Requirement 4.5).
     * </p>
     * * @param userId The ID of the user placing the order.
     * @return The saved Order entity.
     * @throws RuntimeException if user/cart is not found or if stock is insufficient.
     */
    @Override
    @Transactional
    public Order placeOrder(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Cart> cartItems = cartRepository.findByUserId(userId);
        if (cartItems.isEmpty()) throw new RuntimeException("Cart is empty");

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (Cart item : cartItems) {
            Book book = item.getBook();
            if (book.getStock() < item.getQuantity()) throw new RuntimeException("Insufficient stock");

            book.setStock(book.getStock() - item.getQuantity());
            bookRepository.save(book);

            BigDecimal itemPrice = book.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            totalAmount = totalAmount.add(itemPrice);
        }

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalAmount);
        order.setStatus("PENDING");
        order.setOrderDate(LocalDateTime.now());
     
        Order savedOrder = orderRepository.save(order);
        cartRepository.deleteByUserId(userId);
        return savedOrder;
    }
    /**
     *  Retrieves the order history for a specific customer.
     * * @param userId The ID of the customer.
     * @return List of orders associated with the user.
     */
    @Override
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId); 
    }
    /**
     * Administrator view to retrieve all orders in the system.
     * * @return List of all orders.
     */
    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll(); 
    }
    /**
     * Fetches specific order details by its ID.
     * * @param id The Order ID.
     * @return The Order details.
     */
    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }
    /**
     * Administrator function to update order status.
     * Allowed statuses: PENDING, SHIPPED, DELIVERED.
     * * @param orderId The ID of the order to update.
     * @param status The new status string.
     * @return The updated Order entity.
     */
    @Override
    @Transactional
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status.toUpperCase()); 
        return orderRepository.save(order);
    }
}