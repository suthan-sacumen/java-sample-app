package com.example.demo.repository;

import com.example.demo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldSaveAndFindUserById() {
        User user = User.builder()
                .username("john.doe")
                .email("john.doe@example.com")
                .build();

        User savedUser = userRepository.save(user);

        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getUsername()).isEqualTo("john.doe");
        assertThat(savedUser.getEmail()).isEqualTo("john.doe@example.com");

        Optional<User> foundUser = userRepository.findById(savedUser.getId());
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getUsername()).isEqualTo("john.doe");
    }

    @Test
    void shouldReturnEmptyOptionalWhenUserNotFound() {
        Optional<User> result = userRepository.findById(999L);

        assertThat(result).isNotPresent();
    }

    @Test
    void shouldFindAllUsers() {
        User user1 = User.builder()
                .username("alice")
                .email("alice@example.com")
                .build();
        User user2 = User.builder()
                .username("bob")
                .email("bob@example.com")
                .build();

        userRepository.save(user1);
        userRepository.save(user2);

        Iterable<User> users = userRepository.findAll();

        assertThat(users).hasSize(2);
    }

    @Test
    void shouldDeleteUser() {
        User user = User.builder()
                .username("charlie")
                .email("charlie@example.com")
                .build();
        User savedUser = userRepository.save(user);

        userRepository.deleteById(savedUser.getId());

        Optional<User> deletedUser = userRepository.findById(savedUser.getId());
        assertThat(deletedUser).isNotPresent();
    }

    @Test
    void shouldUpdateUserEmail() {
        User user = User.builder()
                .username("dave")
                .email("dave@old.com")
                .build();
        User savedUser = userRepository.save(user);

        savedUser.setEmail("dave@new.com");
        userRepository.save(savedUser);

        Optional<User> updatedUser = userRepository.findById(savedUser.getId());
        assertThat(updatedUser).isPresent();
        assertThat(updatedUser.get().getEmail()).isEqualTo("dave@new.com");
    }
}