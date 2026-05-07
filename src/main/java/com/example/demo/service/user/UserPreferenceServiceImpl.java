package com.example.demo.service.user;

import com.example.demo.model.UserPreference;
import com.example.demo.repository.UserPreferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Service implementation for managing user preferences.
 * Provides business logic for CRUD operations on user preferences.
 */
@Service
public class UserPreferenceServiceImpl implements UserPreferenceService {

    private final UserPreferenceRepository userPreferenceRepository;

    @Autowired
    public UserPreferenceServiceImpl(UserPreferenceRepository userPreferenceRepository) {
        this.userPreferenceRepository = userPreferenceRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserPreference> getUserPreferences(Long userId) {
        return userPreferenceRepository.findByUserId(userId);
    }

    @Override
    @Transactional
    public UserPreference saveOrUpdatePreferences(UserPreference preferences) {
        // Ensure the user ID is set and valid
        if (preferences.getUserId() == null) {
            throw new IllegalArgumentException("User ID must not be null");
        }
        return userPreferenceRepository.save(preferences);
    }

    @Override
    @Transactional
    public void deletePreferences(Long userId) {
        userPreferenceRepository.deleteByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUserId(Long userId) {
        return userPreferenceRepository.existsByUserId(userId);
    }
}