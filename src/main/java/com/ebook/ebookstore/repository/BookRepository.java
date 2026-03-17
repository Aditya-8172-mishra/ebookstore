package com.ebook.ebookstore.repository;

import com.ebook.ebookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Book entity.
 * Includes custom queries for advanced search and filtering by price range.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Advanced search query for books based on title, author, and category.
     * Implements requirements from Image #5.
     */
    @Query("SELECT b FROM Book b WHERE " +
           "(:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:author IS NULL OR LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))) AND " +
           "(:category IS NULL OR LOWER(b.category) LIKE LOWER(CONCAT('%', :category, '%'))) AND " +
           "(b.price BETWEEN :minPrice AND :maxPrice)")
    List<Book> searchBooks(@Param("title") String title, 
                           @Param("author") String author, 
                           @Param("category") String category, 
                           @Param("minPrice") Double minPrice, 
                           @Param("maxPrice") Double maxPrice);
}