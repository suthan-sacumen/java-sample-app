package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    private User validUser;

    @BeforeEach
    void setUp() {
        validUser = new User(1L, "John", "Doe", "john.doe@example.com");
    }

    @Test
    void getUserById_WhenUserExists_ReturnsUser() throws Exception {
        when(userService.findById(1L)).thenReturn(Optional.of(validUser));

        mockMvc.perform(get("/api/users/{id}", 1L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.email").value("john.doe@example.com"));

        verify(userService).findById(1L);
    }

    @Test
    void getUserById_WhenUserNotFound_Returns404() throws Exception {
        when(userService.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/users/{id}", 99L)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(userService).findById(99L);
    }

    @Test
    void getAllUsers_ReturnsListOfUsers() throws Exception {
        User user2 = new User(2L, "Jane", "Smith", "jane.smith@example.com");
        when(userService.findAll()).thenReturn(Arrays.asList(validUser, user2));

        mockMvc.perform(get("/api/users")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));

        verify(userService).findAll();
    }

    @Test
    void createUser_WithValidRequest_ReturnsCreatedUser() throws Exception {
        User newUser = new User(null, "Alice", "Brown", "alice.brown@example.com");
        User savedUser = new User(3L, "Alice", "Brown", "alice.brown@example.com");

        when(userService.save(any(User.class))).thenReturn(savedUser);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newUser)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.firstName").value("Alice"))
                .andExpect(jsonPath("$.lastName").value("Brown"))
                .andExpect(jsonPath("$.email").value("alice.brown@example.com"));

        verify(userService).save(any(User.class));
    }

    @Test
    void createUser_WithMissingFields_ReturnsBadRequest() throws Exception {
        User incompleteUser = new User(null, null, "Brown", "brown@example.com");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(incompleteUser)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateUser_WhenUserExists_ReturnsUpdatedUser() throws Exception {
        User updatedData = new User(null, "Johnny", "Doe", "johnny.doe@example.com");
        User updatedUser = new User(1L, "Johnny", "Doe", "johnny.doe@example.com");

        when(userService.update(eq(1L), any(User.class))).thenReturn(Optional.of(updatedUser));

        mockMvc.perform(put("/api/users/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedData)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstName").value("Johnny"))
                .andExpect(jsonPath("$.lastName").value("Doe"))
                .andExpect(jsonPath("$.email").value("johnny.doe@example.com"));

        verify(userService).update(eq(1L), any(User.class));
    }

    @Test
    void updateUser_WhenUserNotFound_Returns404() throws Exception {
        User updatedData = new User(null, "Ghost", "User", "ghost@example.com");

        when(userService.update(eq(99L), any(User.class))).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/users/{id}", 99L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedData)))
                .andExpect(status().isNotFound());

        verify(userService).update(eq(99L), any(User.class));
    }

    @Test
    void deleteUser_WhenUserExists_Returns204() throws Exception {
        when(userService.delete(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/users/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(userService).delete(1L);
    }

    @Test
    void deleteUser_WhenUserNotFound_Returns404() throws Exception {
        when(userService.delete(99L)).thenReturn(false);

        mockMvc.perform(delete("/api/users/{id}", 99L))
                .andExpect(status().isNotFound());

        verify(userService).delete(99L);
    }

    @Test
    void createUser_WithInvalidEmail_ReturnsBadRequest() throws Exception {
        User invalidEmailUser = new User(null, "Test", "User", "not-an-email");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidEmailUser)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getUserById_WithNegativeId_ReturnsBadRequest() throws Exception {
        mockMvc.perform(get("/api/users/{id}", -1)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createUser_WithDuplicateEmail_ReturnsConflict() throws Exception {
        User duplicateEmailUser = new User(null, "Duplicate", "Email", "john.doe@example.com");
        when(userService.save(any(User.class))).thenThrow(new DuplicateEmailException("Email already exists"));

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicateEmailUser)))
                .andExpect(status().isConflict());
    }

    // Custom exception used in test, does not need to be a public class
    static class DuplicateEmailException extends RuntimeException {
        public DuplicateEmailException(String message) {
            super(message);
        }
    }
}