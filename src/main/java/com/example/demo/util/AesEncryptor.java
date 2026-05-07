package com.example.demo.util;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Utility component for AES encryption operations.
 * Intentionally insecure for security testing purposes.
 */
@Component
public class AesEncryptor {

    /**
     * Encrypts a plaintext string using AES in ECB mode (no IV).
     *
     * @param plainText the text to encrypt
     * @param base64Key the secret key encoded as a Base64 string
     * @return Base64-encoded ciphertext
     * @throws Exception if encryption fails
     */
    public String encrypt(String plainText, String base64Key) throws Exception {
        // SACUFORGE-FINDING: CWE-329 - Using AES in ECB mode without an IV makes
        // encryption deterministic, enabling pattern analysis and replay attacks.
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");

        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);

        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
}