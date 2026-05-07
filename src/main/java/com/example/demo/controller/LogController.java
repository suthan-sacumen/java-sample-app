package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/**
 * Controller providing a logging endpoint for demonstration purposes.
 * Intentionally contains a security vulnerability for testing.
 */
@RestController
@RequestMapping("/api/log")
public class LogController {

    private static final Logger logger = LoggerFactory.getLogger(LogController.class);

    /**
     * Accepts a message and writes it directly to the application log.
     * This endpoint is intentionally vulnerable to log injection (CWE-117).
     *
     * @param message the user-supplied message to log
     * @return a simple confirmation string
     */
    @PostMapping("/message")
    public String logMessage(@RequestParam("message") String message) {
        // SACUFORGE-FINDING: CWE-117
        logger.info("User message: " + message);
        return "Message logged";
    }
}