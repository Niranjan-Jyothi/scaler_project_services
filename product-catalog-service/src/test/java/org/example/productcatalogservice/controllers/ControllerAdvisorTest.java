package org.example.productcatalogservice.controllers;

import org.example.productcatalogservice.exceptions.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ControllerAdvisorTest {

    @InjectMocks
    private controllerAdvisor controllerAdvisor;

    @Test
    void handleIllegalArgumentException_ReturnsBadRequest() {
        // Arrange
        String errorMessage = "Invalid argument provided";
        IllegalArgumentException exception = new IllegalArgumentException(errorMessage);

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleIllegalArgumentException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(errorMessage, response.getBody());
    }

    @Test
    void handleIllegalArgumentException_WithEmptyMessage_ReturnsBadRequest() {
        // Arrange
        IllegalArgumentException exception = new IllegalArgumentException("");

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleIllegalArgumentException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("", response.getBody());
    }

    @Test
    void handleIllegalArgumentException_WithNullMessage_ReturnsBadRequest() {
        // Arrange
        IllegalArgumentException exception = new IllegalArgumentException((String) null);

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleIllegalArgumentException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void handleProductNotFoundException_ReturnsNotFound() {
        // Arrange
        String errorMessage = "Product with requested id not found";
        ProductNotFoundException exception = new ProductNotFoundException(errorMessage);

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleProductNotFoundException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(errorMessage, response.getBody());
    }

    @Test
    void handleProductNotFoundException_WithEmptyMessage_ReturnsNotFound() {
        // Arrange
        ProductNotFoundException exception = new ProductNotFoundException("");

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleProductNotFoundException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("", response.getBody());
    }

    @Test
    void handleProductNotFoundException_WithCustomMessage_ReturnsNotFound() {
        // Arrange
        String errorMessage = "Product ID 123 does not exist in the catalog";
        ProductNotFoundException exception = new ProductNotFoundException(errorMessage);

        // Act
        ResponseEntity<String> response = controllerAdvisor.handleProductNotFoundException(exception);

        // Assert
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(errorMessage, response.getBody());
    }
}
