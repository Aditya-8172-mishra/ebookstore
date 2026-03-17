package com.ebook.ebookstore;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
/**
 * Entry point for the E-Bookstore Application.
 * This class initializes the Spring Boot context and scans all components
 * within the base package to set up the application infrastructure.
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.ebook.ebookstore") //
public class EbookstoreApplication {
	/**
     * Main method which serves as the starting point for the JVM.
     * @param args Command line arguments passed during startup.
     */
    public static void main(String[] args) {
        SpringApplication.run(EbookstoreApplication.class, args);
    }
}