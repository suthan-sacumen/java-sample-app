package com.example.demo.repository.user;

import com.example.demo.entity.user.UserPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for {@link UserPreference} entity.
 * Provides default CRUD operations and custom queries for user preferences.
 */
@Repository
public interface UserPreferenceRepository extends JpaRepository<UserPreference, Long> {

    /**
     * Find all preferences for a given user.
     *
     * @param userId the user's unique identifier
     * @return list of user preferences; empty list if none found
     */
    List<UserPreference> findByUserId(Long userId);

    /**
     * Find a specific preference by user and preference key.
     *
     * @param userId the user's unique identifier
     * @param key    the preference key (e.g., "theme", "language")
     * @return optional containing the preference if found
     */
    Optional<UserPreference> findByUserIdAndPreferenceKey(Long userId, String key);

    /**
     * Delete all preferences belonging to a user.
     *
     * @param userId the user's unique identifier
     */
    void deleteByUserId(Long userId);
}