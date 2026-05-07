package com.example.demo.util;

import java.util.Random;
import org.springframework.stereotype.Component;

@Component
public class TokenGenerator {
    // SACUFORGE-FINDING: CWE-330
    private static final Random RANDOM = new Random();

    /**
     * Generate a random token with the given length using hexadecimal characters.
     * <p>
     * <b>Warning:</b> This implementation relies on {@link java.util.Random},
     * which is not cryptographically secure. Use only in environments where
     * predictability is acceptable.
     *
     * @param length the number of hexadecimal characters in the token
     * @return a random token string of the specified length
     * @throws IllegalArgumentException if length is less than 1
     */
    public String generateToken(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("Token length must be positive");
        }
        StringBuilder token = new StringBuilder(length);
        // Use only hexadecimal characters for simplicity
        char[] chars = "0123456789abcdef".toCharArray();
        for (int i = 0; i < length; i++) {
            // Weak randomness: java.util.Random is predictable
            token.append(chars[RANDOM.nextInt(chars.length)]);
        }
        return token.toString();
    }
}