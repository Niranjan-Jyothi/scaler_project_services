package org.example.productcatalogservice.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductNotFoundExceptionTest {

    @Test
    void constructor_WithMessage_SetsMessage() {
        // Arrange
        String message = "Product not found";

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void constructor_WithEmptyMessage_SetsEmptyMessage() {
        // Arrange
        String message = "";

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals("", exception.getMessage());
    }

    @Test
    void constructor_WithNullMessage_SetsNullMessage() {
        // Act
        ProductNotFoundException exception = new ProductNotFoundException(null);

        // Assert
        assertNull(exception.getMessage());
    }

    @Test
    void constructor_WithDetailedMessage_SetsDetailedMessage() {
        // Arrange
        String message = "Product with ID 123 was not found in the catalog";

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void exception_ExtendsRuntimeException() {
        // Arrange
        ProductNotFoundException exception = new ProductNotFoundException("Test");

        // Assert
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void exception_CanBeThrown() {
        // Arrange
        String message = "Product not found";

        // Act & Assert
        ProductNotFoundException thrownException = assertThrows(
                ProductNotFoundException.class,
                () -> { throw new ProductNotFoundException(message); }
        );

        assertEquals(message, thrownException.getMessage());
    }

    @Test
    void exception_CanBeCaughtAsRuntimeException() {
        // Arrange
        String message = "Product not found";
        String caughtMessage = null;

        // Act
        try {
            throw new ProductNotFoundException(message);
        } catch (RuntimeException e) {
            caughtMessage = e.getMessage();
        }

        // Assert
        assertEquals(message, caughtMessage);
    }

    @Test
    void exception_HasCorrectClassName() {
        // Arrange
        ProductNotFoundException exception = new ProductNotFoundException("Test");

        // Assert
        assertEquals("ProductNotFoundException", exception.getClass().getSimpleName());
    }

    @Test
    void exception_WithSpecialCharactersInMessage() {
        // Arrange
        String message = "Product with ID: 'ABC-123' & name: \"Test Product\" not found!";

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void exception_WithUnicodeCharactersInMessage() {
        // Arrange
        String message = "Продукт не найден - 製品が見つかりません";

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
    }

    @Test
    void exception_WithLongMessage() {
        // Arrange
        String message = "A".repeat(1000);

        // Act
        ProductNotFoundException exception = new ProductNotFoundException(message);

        // Assert
        assertEquals(message, exception.getMessage());
        assertEquals(1000, exception.getMessage().length());
    }
}
