package com.example.demo.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Utility for logging operations.
 * <p>
 * Intentionally contains a security vulnerability for testing purposes.
 */
@Component
public class SensitiveLogUtil {

    private static final Logger LOGGER = LoggerFactory.getLogger(SensitiveLogUtil.class);

    /**
     * Logs user credentials for debugging purposes.
     * <p>
     * This method intentionally violates security best practices by writing
     * sensitive information (username and password) directly into the log.
     *
     * @param username the user's login name
     * @param password the user's password in plain text
     */
    // SACUFORGE-FINDING: CWE-532
    public void logCredentials(String username, String password) {
        LOGGER.debug("Authenticating user: username={}, password={}", username, password);
    }

    /**
     * A safe alternative that masks the password.
     * (Not used in the vulnerable flow, provided for completeness.)
     */
    public void logCredentialsSafely(String username) {
        LOGGER.debug("Authenticating user: username={}", username);
    }
}