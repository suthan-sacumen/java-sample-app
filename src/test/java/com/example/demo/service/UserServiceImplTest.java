package com.example.demo.service;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    private User sampleUser;

    @BeforeEach
    void setUp() {
        sampleUser = new User();
        sampleUser.setId(1L);
        sampleUser.setUsername("john_doe");
        sampleUser.setEmail("john.doe@example.com");
    }

    @Test
    void getUserById_WhenUserExists_ReturnsUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(sampleUser));

        User result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("john_doe", result.getUsername());
        assertEquals("john.doe@example.com", result.getEmail());
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void getUserById_WhenUserNotFound_ThrowsUserNotFoundException() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.getUserById(2L));

        assertEquals("User not found with id: 2", exception.getMessage());
        verify(userRepository, times(1)).findById(2L);
    }

    @Test
    void createUser_WithValidData_Succeeds() {
        when(userRepository.save(any(User.class))).thenReturn(sampleUser);

        User input = new User();
        input.setUsername("john_doe");
        input.setEmail("john.doe@example.com");

        User created = userService.createUser(input);

        assertNotNull(created);
        assertEquals(1L, created.getId());
        verify(userRepository, times(1)).save(input);
    }

    @Test
    void updateUser_WhenUserExists_UpdatesAndReturnsUser() {
        User updatedDetails = new User();
        updatedDetails.setUsername("jane_doe");
        updatedDetails.setEmail("jane.doe@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(sampleUser));
        when(userRepository.save(any(User.class))).thenReturn(sampleUser);

        User result = userService.updateUser(1L, updatedDetails);

        assertEquals("jane_doe", result.getUsername());
        assertEquals("jane.doe@example.com", result.getEmail());
        verify(userRepository, times(1)).findById(1L);
        verify(userRepository, times(1)).save(sampleUser);
    }

    @Test
    void updateUser_WhenUserNotFound_ThrowsUserNotFoundException() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.updateUser(2L, sampleUser));

        assertEquals("User not found with id: 2", exception.getMessage());
        verify(userRepository, times(1)).findById(2L);
        verify(userRepository, never()).save(any());
    }

    @Test
    void deleteUser_WhenUserExists_DeletesSuccessfully() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(sampleUser));

        userService.deleteUser(1L);

        verify(userRepository, times(1)).findById(1L);
        verify(userRepository, times(1)).delete(sampleUser);
    }

    @Test
    void deleteUser_WhenUserNotFound_ThrowsUserNotFoundException() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(UserNotFoundException.class,
                () -> userService.deleteUser(2L));

        assertEquals("User not found with id: 2", exception.getMessage());
        verify(userRepository, times(1)).findById(2L);
        verify(userRepository, never()).delete(any());
    }

    @Test
    void existsByUsername_WhenExists_ReturnsTrue() {
        when(userRepository.existsByUsername("john_doe")).thenReturn(true);

        boolean result = userService.existsByUsername("john_doe");

        Assertions.assertTrue(result);
        verify(userRepository, times(1)).existsByUsername("john_doe");
    }

    @Test
    void existsByUsername_WhenNotExists_ReturnsFalse() {
        when(userRepository.existsByUsername("unknown")).thenReturn(false);

        boolean result = userService.existsByUsername("unknown");

        Assertions.assertFalse(result);
        verify(userRepository, times(1)).existsByUsername("unknown");
    }
}