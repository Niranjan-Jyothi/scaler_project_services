package org.example.userauthservice.services;

import org.example.userauthservice.exceptions.UserAlreadyExistException;
import org.example.userauthservice.exceptions.UserNotRegisteredException;
import org.example.userauthservice.models.User;
import org.example.userauthservice.repos.UserRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepo userRepo;

    @InjectMocks
    private UserService userService;

    // ==================== GET USER BY ID TESTS ====================

    @Test
    void getUserById_WithExistingId_ShouldReturnUser() {
        // Arrange
        Long userId = 1L;
        User expectedUser = new User();
        expectedUser.setId(userId);
        expectedUser.setName("John Doe");
        expectedUser.setEmail("john@example.com");

        when(userRepo.findById(userId)).thenReturn(Optional.of(expectedUser));

        // Act
        User result = userService.getUserById(userId);

        // Assert
        assertNotNull(result);
        assertEquals(userId, result.getId());
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
        verify(userRepo).findById(userId);
    }

    @Test
    void getUserById_WithNonExistingId_ShouldThrowUserNotRegisteredException() {
        // Arrange
        Long userId = 999L;
        when(userRepo.findById(userId)).thenReturn(Optional.empty());

        // Act & Assert
        UserNotRegisteredException exception = assertThrows(
            UserNotRegisteredException.class,
            () -> userService.getUserById(userId)
        );

        assertEquals("user with requested id not found", exception.getMessage());
        verify(userRepo).findById(userId);
    }

    @Test
    void getUserById_WithNullId_ShouldCallRepoWithNull() {
        // Arrange
        when(userRepo.findById(null)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
            UserNotRegisteredException.class,
            () -> userService.getUserById(null)
        );

        verify(userRepo).findById(null);
    }

    // ==================== SAVE USER TESTS ====================

    @Test
    void saveUser_WithNewUser_ShouldSaveAndReturnUser() {
        // Arrange
        User inputUser = new User();
        inputUser.setName("Jane Doe");
        inputUser.setEmail("jane@example.com");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName("Jane Doe");
        savedUser.setEmail("jane@example.com");

        when(userRepo.findByEmail("jane@example.com")).thenReturn(Optional.empty());
        when(userRepo.save(inputUser)).thenReturn(savedUser);

        // Act
        User result = userService.saveUser(inputUser);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Jane Doe", result.getName());
        assertEquals("jane@example.com", result.getEmail());
        verify(userRepo).findByEmail("jane@example.com");
        verify(userRepo).save(inputUser);
    }

    @Test
    void saveUser_WithExistingEmail_ShouldThrowUserAlreadyExistException() {
        // Arrange
        User inputUser = new User();
        inputUser.setName("Jane Doe");
        inputUser.setEmail("existing@example.com");

        User existingUser = new User();
        existingUser.setId(1L);
        existingUser.setEmail("existing@example.com");

        when(userRepo.findByEmail("existing@example.com")).thenReturn(Optional.of(existingUser));

        // Act & Assert
        UserAlreadyExistException exception = assertThrows(
            UserAlreadyExistException.class,
            () -> userService.saveUser(inputUser)
        );

        assertEquals("user already exists", exception.getMessage());
        verify(userRepo).findByEmail("existing@example.com");
        verify(userRepo, never()).save(any(User.class));
    }

    @Test
    void saveUser_WithUserContainingAllFields_ShouldSaveCorrectly() {
        // Arrange
        User inputUser = new User();
        inputUser.setName("Complete User");
        inputUser.setEmail("complete@example.com");
        inputUser.setPassword("hashedPassword");

        User savedUser = new User();
        savedUser.setId(2L);
        savedUser.setName("Complete User");
        savedUser.setEmail("complete@example.com");
        savedUser.setPassword("hashedPassword");

        when(userRepo.findByEmail("complete@example.com")).thenReturn(Optional.empty());
        when(userRepo.save(inputUser)).thenReturn(savedUser);

        // Act
        User result = userService.saveUser(inputUser);

        // Assert
        assertNotNull(result);
        assertEquals(2L, result.getId());
        assertEquals("hashedPassword", result.getPassword());
        verify(userRepo).save(inputUser);
    }

    @Test
    void saveUser_WithNullEmail_ShouldCallRepoWithNullEmail() {
        // Arrange
        User inputUser = new User();
        inputUser.setName("No Email User");
        inputUser.setEmail(null);

        when(userRepo.findByEmail(null)).thenReturn(Optional.empty());
        when(userRepo.save(inputUser)).thenReturn(inputUser);

        // Act
        User result = userService.saveUser(inputUser);

        // Assert
        assertNotNull(result);
        verify(userRepo).findByEmail(null);
        verify(userRepo).save(inputUser);
    }
}
