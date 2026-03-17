package com.ebook.ebookstore.config;

import com.ebook.ebookstore.entity.Book;

import com.ebook.ebookstore.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
/**
 * Configuration class responsible for seeding initial data into the database.
 * This ensures that the application has some sample records (like Books) 
 * to work with immediately after startup.
 */
@Configuration
public class DataSeeder {
	 /**
     * Initializes the database with sample book records if the repository is empty.
     * This bean runs automatically after the Spring Application Context is loaded.
     * * @param repository The BookRepository used to check for existing data and save new records.
     * @return A CommandLineRunner that executes the data seeding logic.
     */
    @Bean
    CommandLineRunner initData(BookRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                Book book = new Book();
                book.setTitle("Java Fundamentals");
                book.setAuthor("Oracle Press");
                book.setPrice(new BigDecimal("599.00"));
                book.setStock(50);
                book.setCategory("Education");
                repository.save(book);
                System.out.println("Seed data for Books loaded successfully.");
            }
        };
    }
}