package com.ebook.ebookstore.service;

import com.ebook.ebookstore.entity.Book;
import java.util.List;

/**
 * Service interface defining book management operations.
 */
public interface BookService {
    Book addBook(Book book);
    
    List<Book> getAllBooks();
    
    Book getBookById(Long id);
    
    // Search and Filter requirement
    List<Book> searchBooks(String title, String author, String category, Double minPrice, Double maxPrice);
    
    // Update requirement
    Book updateBook(Long id, Book bookDetails);
    
    void deleteBook(Long id);
}