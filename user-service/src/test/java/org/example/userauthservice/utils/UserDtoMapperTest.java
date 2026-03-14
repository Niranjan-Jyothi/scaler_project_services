package org.example.userauthservice.utils;

import org.example.userauthservice.dtos.UserDto;
import org.example.userauthservice.models.User;
import org.example.userauthservice.utils.mappers.UserDtoMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserDtoMapperTest {

    // ==================== FROM USER TO DTO TESTS ====================

    @Test
    void fromUser_WithAllFields_ShouldMapCorrectly() {
        // Arrange
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john@example.com");
        user.setPassword("hashedPassword");

        // Act
        UserDto result = UserDtoMapper.from(user);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
    }

    @Test
    void fromUser_ShouldNotIncludePassword() {
        // Arrange
        User user = new User();
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("secretPassword");

        // Act
        UserDto result = UserDtoMapper.from(user);

        // Assert - UserDto doesn't have password field, so it's not mapped
        assertNotNull(result);
        assertEquals("test@example.com", result.getEmail());
    }

    @Test
    void fromUser_WithNullFields_ShouldMapNulls() {
        // Arrange
        User user = new User();
        user.setId(null);
        user.setName(null);
        user.setEmail(null);

        // Act
        UserDto result = UserDtoMapper.from(user);

        // Assert
        assertNotNull(result);
        assertNull(result.getId());
        assertNull(result.getName());
        assertNull(result.getEmail());
    }

    @Test
    void fromUser_WithOnlyId_ShouldMapCorrectly() {
        // Arrange
        User user = new User();
        user.setId(99L);

        // Act
        UserDto result = UserDtoMapper.from(user);

        // Assert
        assertNotNull(result);
        assertEquals(99L, result.getId());
        assertNull(result.getName());
        assertNull(result.getEmail());
    }

    @Test
    void fromUser_WithLongValues_ShouldMapCorrectly() {
        // Arrange
        User user = new User();
        user.setId(Long.MAX_VALUE);
        user.setName("A very long name that might be used in some edge cases");
        user.setEmail("a.very.long.email.address@subdomain.example.com");

        // Act
        UserDto result = UserDtoMapper.from(user);

        // Assert
        assertEquals(Long.MAX_VALUE, result.getId());
        assertEquals("A very long name that might be used in some edge cases", result.getName());
        assertEquals("a.very.long.email.address@subdomain.example.com", result.getEmail());
    }

    // ==================== FROM DTO TO USER TESTS ====================

    @Test
    void fromUserDto_WithAllFields_ShouldMapCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        userDto.setId(1L);
        userDto.setName("Jane Doe");
        userDto.setEmail("jane@example.com");

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert
        assertNotNull(result);
        assertEquals("Jane Doe", result.getName());
        assertEquals("jane@example.com", result.getEmail());
    }

    @Test
    void fromUserDto_ShouldNotMapId() {
        // Arrange - Note: The mapper doesn't map ID from DTO to User
        UserDto userDto = new UserDto();
        userDto.setId(100L);
        userDto.setName("Test User");
        userDto.setEmail("test@example.com");

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert - ID is not mapped based on the implementation
        assertNotNull(result);
        assertNull(result.getId()); // ID is not set in the mapper
        assertEquals("Test User", result.getName());
        assertEquals("test@example.com", result.getEmail());
    }

    @Test
    void fromUserDto_WithNullFields_ShouldMapNulls() {
        // Arrange
        UserDto userDto = new UserDto();
        userDto.setId(null);
        userDto.setName(null);
        userDto.setEmail(null);

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert
        assertNotNull(result);
        assertNull(result.getName());
        assertNull(result.getEmail());
    }

    @Test
    void fromUserDto_WithOnlyEmail_ShouldMapCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        userDto.setEmail("only@email.com");

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert
        assertNotNull(result);
        assertNull(result.getName());
        assertEquals("only@email.com", result.getEmail());
    }

    @Test
    void fromUserDto_WithOnlyName_ShouldMapCorrectly() {
        // Arrange
        UserDto userDto = new UserDto();
        userDto.setName("Only Name");

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert
        assertNotNull(result);
        assertEquals("Only Name", result.getName());
        assertNull(result.getEmail());
    }

    @Test
    void fromUserDto_PasswordShouldNotBeSet() {
        // Arrange
        UserDto userDto = new UserDto();
        userDto.setName("User");
        userDto.setEmail("user@example.com");

        // Act
        User result = UserDtoMapper.from(userDto);

        // Assert - Password should be null as DTO doesn't have password
        assertNull(result.getPassword());
    }
}
