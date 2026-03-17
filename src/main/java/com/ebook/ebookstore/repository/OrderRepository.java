package com.ebook.ebookstore.repository;

import com.ebook.ebookstore.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
/**
 * Repository interface for {@link Order} entity.
 * This interface handles all database abstractions for order management,
 * leveraging Spring Data JPA's method name convention to fetch data.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
	  /**
     * Retrieves the complete list of orders associated with a specific user.
     * Spring Data JPA automatically generates the SQL query based on the 'UserId' property.
     * * @param userId The unique identifier of the user whose orders are being searched.
     * @return A list of {@link Order} objects belonging to the user.
     */
    List<Order> findByUserId(Long userId);
}