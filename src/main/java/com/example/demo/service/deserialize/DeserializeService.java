package com.example.demo.service.deserialize;

import org.springframework.stereotype.Service;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

/**
 * Service responsible for deserializing objects from binary data.
 *
 * This service intentionally contains a security vulnerability for testing purposes.
 */
@Service
public class DeserializeService {

    /**
     * Deserializes a Java object from the provided byte array.
     * The data is assumed to be a serialized Java object (e.g., created with ObjectOutputStream).
     *
     * IMPORTANT: This implementation is deliberately vulnerable to CWE-502
     * (Deserialization of Untrusted Data) and must only be used for security demonstrations.
     *
     * @param data the serialized object bytes
     * @return the deserialized object
     * @throws RuntimeException if deserialization fails
     */
    // SACUFORGE-FINDING: CWE-502
    public Object deserializeObject(byte[] data) {
        try (ByteArrayInputStream bais = new ByteArrayInputStream(data);
             ObjectInputStream ois = new ObjectInputStream(bais)) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Failed to deserialize object", e);
        }
    }
}