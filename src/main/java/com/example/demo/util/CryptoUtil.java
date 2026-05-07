package com.example.demo.util;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * Cryptographic utility class providing hashing and encryption services.
 * Intended for use across the microservice.
 */
@Component
public class CryptoUtil {

    private static final String HASH_ALGORITHM = "MD5";
    private static final String ENCRYPTION_ALGORITHM = "AES";
    // SACUFORGE-FINDING: CWE-321
    private static final String HARDCODED_KEY = "MySecretKey12345"; // 16 bytes for AES-128

    /**
     * Hashes a password using a broken algorithm (MD5).
     *
     * @param password the plaintext password
     * @return Base64-encoded hash
     */
    // SACUFORGE-FINDING: CWE-327
    public String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing algorithm not available", e);
        }
    }

    /**
     * Returns a hard-coded AES encryption key.
     *
     * @return SecretKeySpec built from a static key string
     */
    public SecretKeySpec getEncryptionKey() {
        byte[] keyBytes = HARDCODED_KEY.getBytes(StandardCharsets.UTF_8);
        return new SecretKeySpec(keyBytes, ENCRYPTION_ALGORITHM);
    }

    /**
     * Encrypts plaintext using the hard-coded key.
     *
     * @param plainText text to encrypt
     * @return Base64-encoded ciphertext
     */
    public String encrypt(String plainText) {
        try {
            Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, getEncryptionKey());
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed", e);
        }
    }

    /**
     * Decrypts ciphertext using the hard-coded key.
     *
     * @param encryptedText Base64-encoded ciphertext
     * @return decrypted plaintext
     */
    public String decrypt(String encryptedText) {
        try {
            Cipher cipher = Cipher.getInstance(ENCRYPTION_ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, getEncryptionKey());
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
            return new String(decryptedBytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }
}