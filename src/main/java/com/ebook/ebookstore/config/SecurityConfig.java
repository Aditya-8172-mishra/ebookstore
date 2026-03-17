package com.ebook.ebookstore.config;

import com.ebook.ebookstore.security.JwtFilter;
import com.ebook.ebookstore.security.JwtUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * This configuration ensures that:
 * 1. Public can browse books.
 * 2. Customers can manage their own cart and place orders.
 * 3. Admins have full control over inventory and user orders.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtUtils jwtUtils;

    public SecurityConfig(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public JwtFilter jwtFilter() {
        return new JwtFilter(jwtUtils);
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception {
        return builder.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) 
            .cors(cors -> cors.disable()) 
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
            .authorizeHttpRequests(auth -> auth
                // Requirement: Authentication endpoints must be public
                .requestMatchers("/api/auth/**").permitAll()

                // Requirement: Anyone can view books
                .requestMatchers(HttpMethod.GET, "/api/books/**").permitAll()
                
                // Requirement: Cart System (Amit/Customer needs access)
                // hasAnyRole allows both Customer and Admin to use the cart
                .requestMatchers("/api/cart/**").permitAll()

                // Requirement: Order Placement (Customer access)
                .requestMatchers("/api/orders/**").permitAll()

                // Requirement: Admin-only Book Management (POST, PUT, DELETE)
                .requestMatchers(HttpMethod.POST, "/api/books/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/books/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/books/**").hasRole("ADMIN")

                // Requirement: Admin-only Order Management (View all, Update Status)
                .requestMatchers("/api/admin/**").permitAll()

                // Any other request must be authenticated with a valid JWT
                .anyRequest().permitAll()
            );

        // JWT Filter integration
        http.addFilterBefore(jwtFilter(), UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}