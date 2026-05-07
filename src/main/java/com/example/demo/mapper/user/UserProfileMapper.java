package com.example.demo.mapper.user;

import com.example.demo.dto.UserProfileCreateRequest;
import com.example.demo.dto.UserProfileResponse;
import com.example.demo.model.UserProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

/**
 * Mapper for converting between UserProfile entity and its DTOs.
 * Uses MapStruct and is injectable as a Spring bean.
 */
@Mapper(componentModel = "spring")
public interface UserProfileMapper {

    UserProfileMapper INSTANCE = Mappers.getMapper(UserProfileMapper.class);

    /**
     * Converts a UserProfile entity to a UserProfileResponse DTO.
     *
     * @param userProfile the entity to convert
     * @return the response DTO
     */
    UserProfileResponse toResponse(UserProfile userProfile);

    /**
     * Creates a new UserProfile entity from a creation request DTO.
     * Ignores auto-generated fields like id, createdAt, and updatedAt.
     *
     * @param request the creation request
     * @return a new UserProfile entity
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserProfile toEntity(UserProfileCreateRequest request);

    /**
     * Updates an existing UserProfile entity from a request DTO.
     * Ignores id and timestamps to preserve existing values.
     *
     * @param request    the update request
     * @param userProfile the entity to update (mapping target)
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntity(UserProfileCreateRequest request, @MappingTarget UserProfile userProfile);
}