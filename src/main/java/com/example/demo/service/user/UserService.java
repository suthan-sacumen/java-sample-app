package com.example.demo.service.user;

import com.example.demo.dto.user.UserCreateRequest;
import com.example.demo.dto.user.UserResponse;
import com.example.demo.dto.user.UserUpdateRequest;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UserAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

/**
 * Service interface for managing user operations within the microservice.
 * <p>
 * Provides methods for creating, retrieving, updating, and deleting user accounts,
 * as well as utility operations such as existence checks and activation status toggling.
 * Implementations should handle transactional boundaries, validation, and integration
 * with the underlying persistence layer.
 * </p>
 */
public interface UserService {

    /**
     * Creates a new user account based on the provided request payload.
     *
     * @param request the DTO containing user creation data (must not be null)
     * @return a {@link UserResponse} representing the newly created user
     * @throws UserAlreadyExistsException if a user with the same email or username already exists
     * @throws IllegalArgumentException   if the request fails validation constraints
     */
    UserResponse createUser(UserCreateRequest request);

    /**
     * Retrieves a user by their unique identifier.
     *
     * @param userId the UUID of the user to retrieve
     * @return the {@link UserResponse} for the found user
     * @throws ResourceNotFoundException if no user exists with the given ID
     */
    UserResponse getUserById(UUID userId);

    /**
     * Retrieves a user by their email address. Returns an empty {@link Optional}
     * if no user is found rather than throwing an exception.
     *
     * @param email the email address to search for
     * @return an {@link Optional} containing the user, or empty if not found
     */
    Optional<UserResponse> getUserByEmail(String email);

    /**
     * Retrieves all users with pagination support.
     *
     * @param pageable the pagination and sorting parameters
     * @return a {@link Page} of {@link UserResponse} objects
     */
    Page<UserResponse> getAllUsers(Pageable pageable);

    /**
     * Updates an existing user's information.
     *
     * @param userId  the UUID of the user to update
     * @param request the DTO containing the fields to update (partial updates supported)
     * @return the updated {@link UserResponse}
     * @throws ResourceNotFoundException if no user exists with the given ID
     */
    UserResponse updateUser(UUID userId, UserUpdateRequest request);

    /**
     * Deletes a user account permanently from the system.
     *
     * @param userId the UUID of the user to delete
     * @throws ResourceNotFoundException if no user exists with the given ID
     */
    void deleteUser(UUID userId);

    /**
     * Checks whether a user with the given email address exists in the system.
     *
     * @param email the email address to check
     * @return {@code true} if a user with the email exists, {@code false} otherwise
     */
    boolean existsByEmail(String email);

    /**
     * Checks whether a user with the given username exists in the system.
     *
     * @param username the username to check
     * @return {@code true} if a user with the username exists, {@code false} otherwise
     */
    boolean existsByUsername(String username);

    /**
     * Toggles the active status of a user account. If the user is currently active,
     * they will be deactivated, and vice versa.
     *
     * @param userId the UUID of the user whose status should be toggled
     * @return the updated {@link UserResponse} reflecting the new activation state
     * @throws ResourceNotFoundException if no user exists with the given ID
     */
    UserResponse toggleUserActiveStatus(UUID userId);

    /**
     * Retrieves the total count of registered users in the system.
     *
     * @return the total number of users
     */
    long getUserCount();
}