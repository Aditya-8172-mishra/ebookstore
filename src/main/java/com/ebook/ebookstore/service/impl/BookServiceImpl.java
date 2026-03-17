package com.ebook.ebookstore.service.impl;

import com.ebook.ebookstore.entity.Book;
import com.ebook.ebookstore.repository.BookRepository;
import com.ebook.ebookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 *  Service implementation for Book Catalog and Inventory Management.
 * This class handles book life-cycle, complex searching, and stock tracking.
 */
@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;
    /**
     * Adds a new book to the catalog.
     * Used by Admin to initialize stock levels.
     */
    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }
    /**
     *  Fetches all available books for the customer storefront.
     */
    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    /**
     *  Fetches specific book details by ID.
     */
    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    /**
     * Advanced Search and Filtering.
     * Supports filtering by Title, Author, Category, and Price Range.
     */
    @Override
    public List<Book> searchBooks(String title, String author, String category, Double minPrice, Double maxPrice) {
        // Default prices if null
        Double min = (minPrice == null) ? 0.0 : minPrice;
        Double max = (maxPrice == null) ? Double.MAX_VALUE : maxPrice;
        return bookRepository.searchBooks(title, author, category, min, max);
    }
    /**
     *  Updates book details and stock levels.
     * Crucial for inventory management when stock is replenished or price changes.
     */
    @Override
    public Book updateBook(Long id, Book bookDetails) {
        Book book = getBookById(id);
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());
        book.setStock(bookDetails.getStock());
        book.setCategory(bookDetails.getCategory());
        book.setPopularityScore(bookDetails.getPopularityScore());
        return bookRepository.save(book);
    }
    /**
     *  Removes a book from the catalog.
     */
    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}