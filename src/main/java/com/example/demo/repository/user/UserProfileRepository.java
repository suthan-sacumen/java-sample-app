package com.example.demo.repository.user;

import com.example.demo.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link UserProfile} entities.
 * Provides standard CRUD operations and custom query methods.
 */
@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

    /**
     * Find a user profile by the associated user's email address.
     *
     * @param email the email to search for
     * @return an Optional containing the matching profile, or empty if not found
     */
    Optional<UserProfile> findByEmail(String email);

    /**
     * Find a user profile by the associated user's username.
     *
     * @param username the username to search for
     * @return an Optional containing the matching profile, or empty if not found
     */
    Optional<UserProfile> findByUsername(String username);

    /**
     * Check if a profile exists for a given email address.
     *
     * @param email the email to check
     * @return true if a profile exists, false otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Custom JPQL query to find a profile by user ID and fetch its associated
     * preferences eagerly.
     *
     * @param userId the user ID
     * @return an Optional containing the profile with preferences, or empty if not found
     */
    @Query("SELECT p FROM UserProfile p JOIN FETCH p.preferences WHERE p.user.id = :userId")
    Optional<UserProfile> findProfileWithPreferencesByUserId(@Param("userId") Long userId);
}