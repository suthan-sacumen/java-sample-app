package com.example.demo.service.user;

import com.example.demo.dto.UserProfileDto;
import com.example.demo.entity.UserProfile;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.UserProfileMapper;
import com.example.demo.repository.UserProfileRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of {@link UserProfileService} providing business logic
 * for user profile operations.
 */
@Service
public class UserProfileServiceImpl implements UserProfileService {

    private static final Logger LOG = LoggerFactory.getLogger(UserProfileServiceImpl.class);

    private final UserProfileRepository userProfileRepository;
    private final UserProfileMapper userProfileMapper;

    public UserProfileServiceImpl(UserProfileRepository userProfileRepository,
                                  UserProfileMapper userProfileMapper) {
        this.userProfileRepository = userProfileRepository;
        this.userProfileMapper = userProfileMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public UserProfileDto getUserProfile(Long userId) {
        LOG.debug("Fetching user profile for userId: {}", userId);
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found for userId: " + userId));
        return userProfileMapper.toDto(profile);
    }

    @Override
    @Transactional
    public UserProfileDto createUserProfile(UserProfileDto profileDto) {
        LOG.debug("Creating user profile for userId: {}", profileDto.getUserId());
        if (userProfileRepository.existsByUserId(profileDto.getUserId())) {
            throw new IllegalArgumentException("Profile already exists for userId: " + profileDto.getUserId());
        }
        UserProfile profile = userProfileMapper.toEntity(profileDto);
        UserProfile savedProfile = userProfileRepository.save(profile);
        LOG.info("User profile created with id: {}", savedProfile.getId());
        return userProfileMapper.toDto(savedProfile);
    }

    @Override
    @Transactional
    public UserProfileDto updateUserProfile(Long userId, UserProfileDto profileDto) {
        LOG.debug("Updating user profile for userId: {}", userId);
        UserProfile existingProfile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found for userId: " + userId));
        userProfileMapper.updateEntityFromDto(profileDto, existingProfile);
        UserProfile updatedProfile = userProfileRepository.save(existingProfile);
        LOG.info("User profile updated for userId: {}", userId);
        return userProfileMapper.toDto(updatedProfile);
    }

    @Override
    @Transactional
    public void deleteUserProfile(Long userId) {
        LOG.debug("Deleting user profile for userId: {}", userId);
        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found for userId: " + userId));
        userProfileRepository.delete(profile);
        LOG.info("User profile deleted for userId: {}", userId);
    }
}