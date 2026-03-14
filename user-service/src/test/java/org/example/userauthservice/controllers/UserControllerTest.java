package org.example.userauthservice.controllers;

import org.example.userauthservice.dtos.UserDto;
import org.example.userauthservice.models.User;
import org.example.userauthservice.services.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    // ==================== GET USER BY ID TESTS ====================

    @Test
    void getUserById_WithExistingId_ShouldReturnUserDto() {
        // Arrange
        Long userId = 1L;
        User user = new User();
        user.setId(userId);
        user.setName("John Doe");
        user.setEmail("john@example.com");

        when(userService.getUserById(userId)).thenReturn(user);

        // Act
        UserDto result = userController.getUserById(userId);

        // Assert
        assertNotNull(result);
        assertEquals(userId, result.getId());
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
        verify(userService).getUserById(userId);
    }

    @Test
    void getUserById_ShouldMapAllFieldsCorrectly() {
        // Arrange
        Long userId = 2L;
        User user = new User();
        user.setId(userId);
        user.setName("Jane Smith");
        user.setEmail("jane@example.com");

        when(userService.getUserById(userId)).thenReturn(user);

        // Act
        UserDto result = userController.getUserById(userId);

        // Assert
        assertEquals(userId, result.getId());
        assertEquals("Jane Smith", result.getName());
        assertEquals("jane@example.com", result.getEmail());
    }

    @Test
    void getUserById_WithDifferentId_ShouldCallServiceWithCorrectId() {
        // Arrange
        Long userId = 999L;
        User user = new User();
        user.setId(userId);
        user.setName("Test User");
        user.setEmail("test@example.com");

        when(userService.getUserById(userId)).thenReturn(user);

        // Act
        userController.getUserById(userId);

        // Assert
        verify(userService).getUserById(userId);
    }

    // ==================== CREATE USER TESTS ====================

    @Test
    void createUser_WithValidUserDto_ShouldReturnCreatedUserDto() {
        // Arrange
        UserDto inputDto = new UserDto();
        inputDto.setName("New User");
        inputDto.setEmail("new@example.com");

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setName("New User");
        savedUser.setEmail("new@example.com");

        when(userService.saveUser(any(User.class))).thenReturn(savedUser);

        // Act
        UserDto result = userController.createUser(inputDto);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("New User", result.getName());
        assertEquals("new@example.com", result.getEmail());
        verify(userService).saveUser(any(User.class));
    }

    @Test
    void createUser_ShouldConvertDtoToUserAndBack() {
        // Arrange
        UserDto inputDto = new UserDto();
        inputDto.setName("Convert Test");
        inputDto.setEmail("convert@example.com");

        User savedUser = new User();
        savedUser.setId(5L);
        savedUser.setName("Convert Test");
        savedUser.setEmail("convert@example.com");

        when(userService.saveUser(any(User.class))).thenReturn(savedUser);

        // Act
        UserDto result = userController.createUser(inputDto);

        // Assert
        assertEquals(5L, result.getId());
        assertEquals("Convert Test", result.getName());
        assertEquals("convert@example.com", result.getEmail());
    }

    @Test
    void createUser_WithMinimalData_ShouldStillWork() {
        // Arrange
        UserDto inputDto = new UserDto();
        inputDto.setEmail("minimal@example.com");

        User savedUser = new User();
        savedUser.setId(3L);
        savedUser.setEmail("minimal@example.com");

        when(userService.saveUser(any(User.class))).thenReturn(savedUser);

        // Act
        UserDto result = userController.createUser(inputDto);

        // Assert
        assertNotNull(result);
        assertEquals(3L, result.getId());
        assertEquals("minimal@example.com", result.getEmail());
    }

    @Test
    void createUser_ShouldPassUserToService() {
        // Arrange
        UserDto inputDto = new UserDto();
        inputDto.setName("Service Test");
        inputDto.setEmail("service@example.com");

        User savedUser = new User();
        savedUser.setId(4L);
        savedUser.setName("Service Test");
        savedUser.setEmail("service@example.com");

        when(userService.saveUser(any(User.class))).thenReturn(savedUser);

        // Act
        userController.createUser(inputDto);

        // Assert
        verify(userService, times(1)).saveUser(any(User.class));
    }
}
