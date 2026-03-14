package org.example.userauthservice.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {

    // ==================== INCORRECT PASSWORD EXCEPTION TESTS ====================

    @Test
    void incorrectPasswordException_WithMessage_ShouldStoreMessage() {
        // Arrange
        String message = "Incorrect password provided";

        // Act
        IncorrectPasswordException exception = new IncorrectPasswordException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void incorrectPasswordException_ShouldExtendRuntimeException() {
        // Arrange & Act
        IncorrectPasswordException exception = new IncorrectPasswordException("Test");

        // Assert
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void incorrectPasswordException_WithNullMessage_ShouldAcceptNull() {
        // Arrange & Act
        IncorrectPasswordException exception = new IncorrectPasswordException(null);

        // Assert
        assertNull(exception.getMessage());
    }

    @Test
    void incorrectPasswordException_WithEmptyMessage_ShouldAcceptEmpty() {
        // Arrange & Act
        IncorrectPasswordException exception = new IncorrectPasswordException("");

        // Assert
        assertEquals("", exception.getMessage());
    }

    @Test
    void incorrectPasswordException_CanBeThrown() {
        // Assert
        assertThrows(IncorrectPasswordException.class, () -> {
            throw new IncorrectPasswordException("Password does not match");
        });
    }

    @Test
    void incorrectPasswordException_ThrownWithCorrectMessage() {
        // Arrange
        String expectedMessage = "Password does not match";

        // Act & Assert
        IncorrectPasswordException exception = assertThrows(
            IncorrectPasswordException.class,
            () -> { throw new IncorrectPasswordException(expectedMessage); }
        );

        assertEquals(expectedMessage, exception.getMessage());
    }

    // ==================== USER ALREADY EXIST EXCEPTION TESTS ====================

    @Test
    void userAlreadyExistException_WithMessage_ShouldStoreMessage() {
        // Arrange
        String message = "User already exists in the system";

        // Act
        UserAlreadyExistException exception = new UserAlreadyExistException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void userAlreadyExistException_ShouldExtendRuntimeException() {
        // Arrange & Act
        UserAlreadyExistException exception = new UserAlreadyExistException("Test");

        // Assert
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void userAlreadyExistException_WithNullMessage_ShouldAcceptNull() {
        // Arrange & Act
        UserAlreadyExistException exception = new UserAlreadyExistException(null);

        // Assert
        assertNull(exception.getMessage());
    }

    @Test
    void userAlreadyExistException_WithEmptyMessage_ShouldAcceptEmpty() {
        // Arrange & Act
        UserAlreadyExistException exception = new UserAlreadyExistException("");

        // Assert
        assertEquals("", exception.getMessage());
    }

    @Test
    void userAlreadyExistException_CanBeThrown() {
        // Assert
        assertThrows(UserAlreadyExistException.class, () -> {
            throw new UserAlreadyExistException("Email already registered");
        });
    }

    @Test
    void userAlreadyExistException_ThrownWithCorrectMessage() {
        // Arrange
        String expectedMessage = "Please try different email Id";

        // Act & Assert
        UserAlreadyExistException exception = assertThrows(
            UserAlreadyExistException.class,
            () -> { throw new UserAlreadyExistException(expectedMessage); }
        );

        assertEquals(expectedMessage, exception.getMessage());
    }

    // ==================== USER NOT REGISTERED EXCEPTION TESTS ====================

    @Test
    void userNotRegisteredException_WithMessage_ShouldStoreMessage() {
        // Arrange
        String message = "User is not registered in the system";

        // Act
        UserNotRegisteredException exception = new UserNotRegisteredException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void userNotRegisteredException_ShouldExtendRuntimeException() {
        // Arrange & Act
        UserNotRegisteredException exception = new UserNotRegisteredException("Test");

        // Assert
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void userNotRegisteredException_WithNullMessage_ShouldAcceptNull() {
        // Arrange & Act
        UserNotRegisteredException exception = new UserNotRegisteredException(null);

        // Assert
        assertNull(exception.getMessage());
    }

    @Test
    void userNotRegisteredException_WithEmptyMessage_ShouldAcceptEmpty() {
        // Arrange & Act
        UserNotRegisteredException exception = new UserNotRegisteredException("");

        // Assert
        assertEquals("", exception.getMessage());
    }

    @Test
    void userNotRegisteredException_CanBeThrown() {
        // Assert
        assertThrows(UserNotRegisteredException.class, () -> {
            throw new UserNotRegisteredException("Please register first");
        });
    }

    @Test
    void userNotRegisteredException_ThrownWithCorrectMessage() {
        // Arrange
        String expectedMessage = "Please register first";

        // Act & Assert
        UserNotRegisteredException exception = assertThrows(
            UserNotRegisteredException.class,
            () -> { throw new UserNotRegisteredException(expectedMessage); }
        );

        assertEquals(expectedMessage, exception.getMessage());
    }

    // ==================== EXCEPTION INHERITANCE TESTS ====================

    @Test
    void allExceptions_ShouldBeThrowable() {
        // Assert
        assertTrue(Throwable.class.isAssignableFrom(IncorrectPasswordException.class));
        assertTrue(Throwable.class.isAssignableFrom(UserAlreadyExistException.class));
        assertTrue(Throwable.class.isAssignableFrom(UserNotRegisteredException.class));
    }

    @Test
    void allExceptions_ShouldBeRuntimeExceptions() {
        // Assert
        assertTrue(RuntimeException.class.isAssignableFrom(IncorrectPasswordException.class));
        assertTrue(RuntimeException.class.isAssignableFrom(UserAlreadyExistException.class));
        assertTrue(RuntimeException.class.isAssignableFrom(UserNotRegisteredException.class));
    }

    @Test
    void incorrectPasswordException_CanBeCaughtAsRuntimeException() {
        // Arrange
        boolean caught = false;

        // Act
        try {
            throw new IncorrectPasswordException("test");
        } catch (RuntimeException e) {
            caught = true;
        }

        // Assert
        assertTrue(caught);
    }

    @Test
    void userAlreadyExistException_CanBeCaughtAsRuntimeException() {
        // Arrange
        boolean caught = false;

        // Act
        try {
            throw new UserAlreadyExistException("test");
        } catch (RuntimeException e) {
            caught = true;
        }

        // Assert
        assertTrue(caught);
    }

    @Test
    void userNotRegisteredException_CanBeCaughtAsRuntimeException() {
        // Arrange
        boolean caught = false;

        // Act
        try {
            throw new UserNotRegisteredException("test");
        } catch (RuntimeException e) {
            caught = true;
        }

        // Assert
        assertTrue(caught);
    }
}
