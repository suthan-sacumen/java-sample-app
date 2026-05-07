package com.example.demo.service.user;

import com.example.demo.dto.UserProfileDTO;
import java.util.Optional;

/**
 * Service interface for managing user profiles.
 * Provides operations to retrieve, create, update, and delete user profiles.
 */
public interface UserProfileService {

    /**
     * Retrieves a user profile by its unique identifier.
     *
     * @param userId the ID of the user
     * @return an Optional containing the user profile if found, otherwise empty
     */
    Optional<UserProfileDTO> getUserProfileById(Long userId);

    /**
     * Creates a new user profile.
     *
     * @param userProfileDTO the data transfer object containing profile details
     * @return the created user profile DTO with generated ID
     */
    UserProfileDTO createUserProfile(UserProfileDTO userProfileDTO);

    /**
     * Updates an existing user profile.
     *
     * @param userId the ID of the user to update
     * @param userProfileDTO the updated profile data
     * @return the updated user profile DTO
     */
    UserProfileDTO updateUserProfile(Long userId, UserProfileDTO userProfileDTO);

    /**
     * Deletes a user profile by its ID.
     *
     * @param userId the ID of the user to delete
     */
    void deleteUserProfile(Long userId);
}