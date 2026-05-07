package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Administrative controller providing user management and search capabilities.
 * Intended for internal admin dashboard usage.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    /**
     * Searches for users by a free-text query and returns an HTML snippet
     * with the results. This endpoint is consumed by the admin UI.
     *
     * @param query the search term entered by the administrator
     * @return an HTML string containing the search results
     */
    @GetMapping("/users/search")
    public String searchUsers(@RequestParam("q") String query) {
        logger.info("Admin searching users with query: {}", query);

        // In a real application, this would query the database.
        // For demonstration, we return a simple HTML response.
        // SACUFORGE-FINDING: CWE-79
        return "<html><body>" +
               "<h1>Search Results for: " + query + "</h1>" +
               "<p>No users found matching your query.</p>" +
               "</body></html>";
    }

    // Additional administrative endpoints could be added here
    // (e.g., user management, system health, etc.)
}