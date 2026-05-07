package com.example.demo.service.user;

import com.example.demo.model.UserPreference;
import java.util.Optional;

/**
 * Service interface for managing user-specific preferences.
 */
public interface UserPreferenceService {

    /**
     * Retrieves the preferences for a given user.
     *
     * @param userId the unique identifier of the user
     * @return an Optional containing the user preferences if found
     */
    Optional<UserPreference> getPreferences(String userId);

    /**
     * Creates or updates the preferences for a user.
     *
     * @param userId      the unique identifier of the user
     * @param preferences the preference data to store
     * @return the persisted UserPreference object
     */
    UserPreference savePreferences(String userId, UserPreference preferences);

    /**
     * Deletes all preferences for a user.
     *
     * @param userId the unique identifier of the user
     */
    void deletePreferences(String userId);

    /**
     * Updates a specific preference key for a user.
     *
     * @param userId the unique identifier of the user
     * @param key    the preference key
     * @param value  the new value for the preference
     * @return the updated UserPreference object
     */
    UserPreference updatePreference(String userId, String key, String value);
}