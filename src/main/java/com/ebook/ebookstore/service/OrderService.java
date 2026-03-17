package com.ebook.ebookstore.service;

import com.ebook.ebookstore.entity.Order;
import java.util.List;

/**
 * Service interface for managing book orders.
 * Defines operations for both customers and administrators.
 */
public interface OrderService {

    /** * Requirement 3.1: Place a new order for a user.
     * Logic includes stock check and inventory deduction.
     */
    Order placeOrder(Long userId);

    /** * Requirement 3.2: Retrieve order history for a specific customer.
     */
    List<Order> getOrdersByUserId(Long userId);

    /** * Requirement 3.3: Retrieve all orders for administrative view.
     */
    List<Order> getAllOrders(); 

    /** * Requirement 3.5: Get specific order details by ID.
     */
    Order getOrderById(Long id); 

    /** * Requirement 3.4: Update the status of an order (PENDING, SHIPPED, DELIVERED).
     */
    Order updateOrderStatus(Long orderId, String status);
}