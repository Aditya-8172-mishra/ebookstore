package com.ebook.ebookstore.controller;

import com.ebook.ebookstore.entity.Order;
import com.ebook.ebookstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controller for managing customer and administrator orders.
 * Handles order placement, history retrieval, and status updates.
 * Base Path: /api/admin/orders
 */
@RestController
@RequestMapping("/api/admin/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * Place a new order for a customer.
     * Logic: Extracts userId from payload and processes the order.
     * Endpoint: POST /api/admin/orders
     */
    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Object> payload) {
        try {
            if (!payload.containsKey("userId")) {
                return ResponseEntity.badRequest().body("Error: userId is required");
            }

            Long userId = Long.valueOf(payload.get("userId").toString());
            Order savedOrder = orderService.placeOrder(userId);
            return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Order failed: " + e.getMessage());
        }
    }

    /**
     *  Retrieve order history for a specific customer.
     * Endpoint: GET /api/admin/orders/user/{userId}
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(@PathVariable Long userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        return ResponseEntity.ok(orders);
    }

    /**
     *  Administrator view to see all orders in the system.
     * Endpoint: GET /api/admin/orders
     */
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> allOrders = orderService.getAllOrders();
        return ResponseEntity.ok(allOrders);
    }

    /**
     * Get specific order details by Order ID.
     * Endpoint: GET /api/admin/orders/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }

    /**
     * Administrator function to update order status.
     * Valid Statuses: PENDING, SHIPPED, DELIVERED.
     * Endpoint: PUT /api/admin/orders/{id}/status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(updatedOrder);
    }
}