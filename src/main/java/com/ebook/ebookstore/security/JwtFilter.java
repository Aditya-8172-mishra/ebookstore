package com.ebook.ebookstore.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

/**
 * Final JwtFilter for E-Bookstore.
 * This filter intercepts every request to validate the JWT token.
 * Fixed: Handles roles directly since token already contains 'ROLE_' prefix.
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);
    private final JwtUtils jwtUtils;

    public JwtFilter(JwtUtils jwtUtils) {
        this.jwtUtils = jwtUtils;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
    	 /** Extracting 'Authorization' header from the request */
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String email = null;

        /** Checking if Bearer Token is present */
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            try {
                email = jwtUtils.getEmailFromToken(token);
            } catch (Exception e) {
                logger.error("Token se email nikalne mein error: {}", e.getMessage());
            }
        }

        /** Proceeding with authentication if token is valid and not already authenticated */
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            if (jwtUtils.validateToken(token)) {
            	 /** Extracting User Role for Role-Based Access Control (RBAC) */
                String role = jwtUtils.getRoleFromToken(token);
                
                /** Ensuring 'ROLE_' prefix for Spring Security compatibility (e.g., ROLE_CUSTOMER, ROLE_ADMIN) */
                String roleWithPrefix = role.startsWith("ROLE_") ? role : "ROLE_" + role;
                SimpleGrantedAuthority authority = new SimpleGrantedAuthority(roleWithPrefix);
                
                /** Creating Authentication Object with authorities  */
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        email, 
                        null, 
                        Collections.singletonList(authority)
                );

                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                /** Storing authentication in SecurityContext to grant access */
                SecurityContextHolder.getContext().setAuthentication(authentication);
                
                logger.info("User {} authenticated successfully with role {}", email, role);
            } else {
                logger.warn("JWT Validation failed for token");
            }
        }
        
        // Filter chain ko aage badhana
        filterChain.doFilter(request, response);
    }
}