package org.example.paymentservice.dtos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentRequestDtoTest {

    private PaymentRequestDto paymentRequestDto;

    @BeforeEach
    void setUp() {
        paymentRequestDto = new PaymentRequestDto();
    }

    @Test
    void setAmount_AndGetAmount_ReturnsCorrectValue() {
        // Arrange
        Long amount = 10000L;

        // Act
        paymentRequestDto.setAmount(amount);

        // Assert
        assertEquals(amount, paymentRequestDto.getAmount());
    }

    @Test
    void setOrderId_AndGetOrderId_ReturnsCorrectValue() {
        // Arrange
        String orderId = "ORDER123";

        // Act
        paymentRequestDto.setOrderId(orderId);

        // Assert
        assertEquals(orderId, paymentRequestDto.getOrderId());
    }

    @Test
    void setPhoneNumber_AndGetPhoneNumber_ReturnsCorrectValue() {
        // Arrange
        String phoneNumber = "+1234567890";

        // Act
        paymentRequestDto.setPhoneNumber(phoneNumber);

        // Assert
        assertEquals(phoneNumber, paymentRequestDto.getPhoneNumber());
    }

    @Test
    void setName_AndGetName_ReturnsCorrectValue() {
        // Arrange
        String name = "John Doe";

        // Act
        paymentRequestDto.setName(name);

        // Assert
        assertEquals(name, paymentRequestDto.getName());
    }

    @Test
    void setEmail_AndGetEmail_ReturnsCorrectValue() {
        // Arrange
        String email = "john@example.com";

        // Act
        paymentRequestDto.setEmail(email);

        // Assert
        assertEquals(email, paymentRequestDto.getEmail());
    }

    @Test
    void setAmount_WithNull_ReturnsNull() {
        // Act
        paymentRequestDto.setAmount(null);

        // Assert
        assertNull(paymentRequestDto.getAmount());
    }

    @Test
    void setOrderId_WithNull_ReturnsNull() {
        // Act
        paymentRequestDto.setOrderId(null);

        // Assert
        assertNull(paymentRequestDto.getOrderId());
    }

    @Test
    void setPhoneNumber_WithNull_ReturnsNull() {
        // Act
        paymentRequestDto.setPhoneNumber(null);

        // Assert
        assertNull(paymentRequestDto.getPhoneNumber());
    }

    @Test
    void setName_WithNull_ReturnsNull() {
        // Act
        paymentRequestDto.setName(null);

        // Assert
        assertNull(paymentRequestDto.getName());
    }

    @Test
    void setEmail_WithNull_ReturnsNull() {
        // Act
        paymentRequestDto.setEmail(null);

        // Assert
        assertNull(paymentRequestDto.getEmail());
    }

    @Test
    void setAmount_WithZero_ReturnsZero() {
        // Act
        paymentRequestDto.setAmount(0L);

        // Assert
        assertEquals(0L, paymentRequestDto.getAmount());
    }

    @Test
    void setAmount_WithNegativeValue_ReturnsNegativeValue() {
        // Act
        paymentRequestDto.setAmount(-100L);

        // Assert
        assertEquals(-100L, paymentRequestDto.getAmount());
    }

    @Test
    void setAmount_WithMaxLongValue_ReturnsMaxLongValue() {
        // Act
        paymentRequestDto.setAmount(Long.MAX_VALUE);

        // Assert
        assertEquals(Long.MAX_VALUE, paymentRequestDto.getAmount());
    }

    @Test
    void setOrderId_WithEmptyString_ReturnsEmptyString() {
        // Act
        paymentRequestDto.setOrderId("");

        // Assert
        assertEquals("", paymentRequestDto.getOrderId());
    }

    @Test
    void setPhoneNumber_WithEmptyString_ReturnsEmptyString() {
        // Act
        paymentRequestDto.setPhoneNumber("");

        // Assert
        assertEquals("", paymentRequestDto.getPhoneNumber());
    }

    @Test
    void setName_WithEmptyString_ReturnsEmptyString() {
        // Act
        paymentRequestDto.setName("");

        // Assert
        assertEquals("", paymentRequestDto.getName());
    }

    @Test
    void setEmail_WithEmptyString_ReturnsEmptyString() {
        // Act
        paymentRequestDto.setEmail("");

        // Assert
        assertEquals("", paymentRequestDto.getEmail());
    }

    @Test
    void setName_WithSpecialCharacters_ReturnsCorrectValue() {
        // Arrange
        String name = "John O'Brien-Smith";

        // Act
        paymentRequestDto.setName(name);

        // Assert
        assertEquals(name, paymentRequestDto.getName());
    }

    @Test
    void setEmail_WithSpecialCharacters_ReturnsCorrectValue() {
        // Arrange
        String email = "john+test@example.co.uk";

        // Act
        paymentRequestDto.setEmail(email);

        // Assert
        assertEquals(email, paymentRequestDto.getEmail());
    }

    @Test
    void setPhoneNumber_WithInternationalFormat_ReturnsCorrectValue() {
        // Arrange
        String phoneNumber = "+44 20 7946 0958";

        // Act
        paymentRequestDto.setPhoneNumber(phoneNumber);

        // Assert
        assertEquals(phoneNumber, paymentRequestDto.getPhoneNumber());
    }

    @Test
    void newInstance_AllFieldsAreNull() {
        // Act
        PaymentRequestDto dto = new PaymentRequestDto();

        // Assert
        assertNull(dto.getAmount());
        assertNull(dto.getOrderId());
        assertNull(dto.getPhoneNumber());
        assertNull(dto.getName());
        assertNull(dto.getEmail());
    }

    @Test
    void setAllFields_GetAllFieldsReturnsCorrectValues() {
        // Arrange
        Long amount = 5000L;
        String orderId = "ORD456";
        String phoneNumber = "+9876543210";
        String name = "Jane Doe";
        String email = "jane@example.com";

        // Act
        paymentRequestDto.setAmount(amount);
        paymentRequestDto.setOrderId(orderId);
        paymentRequestDto.setPhoneNumber(phoneNumber);
        paymentRequestDto.setName(name);
        paymentRequestDto.setEmail(email);

        // Assert
        assertEquals(amount, paymentRequestDto.getAmount());
        assertEquals(orderId, paymentRequestDto.getOrderId());
        assertEquals(phoneNumber, paymentRequestDto.getPhoneNumber());
        assertEquals(name, paymentRequestDto.getName());
        assertEquals(email, paymentRequestDto.getEmail());
    }

    @Test
    void paymentRequestDto_HasAmountField() throws NoSuchFieldException {
        // Assert - verify field exists and is of correct type
        java.lang.reflect.Field field = PaymentRequestDto.class.getDeclaredField("amount");
        assertEquals(Long.class, field.getType());
    }

    @Test
    void paymentRequestDto_HasOrderIdField() throws NoSuchFieldException {
        // Assert - verify field exists and is of correct type
        java.lang.reflect.Field field = PaymentRequestDto.class.getDeclaredField("orderId");
        assertEquals(String.class, field.getType());
    }

    @Test
    void paymentRequestDto_HasPhoneNumberField() throws NoSuchFieldException {
        // Assert - verify field exists and is of correct type
        java.lang.reflect.Field field = PaymentRequestDto.class.getDeclaredField("phoneNumber");
        assertEquals(String.class, field.getType());
    }

    @Test
    void paymentRequestDto_HasNameField() throws NoSuchFieldException {
        // Assert - verify field exists and is of correct type
        java.lang.reflect.Field field = PaymentRequestDto.class.getDeclaredField("name");
        assertEquals(String.class, field.getType());
    }

    @Test
    void paymentRequestDto_HasEmailField() throws NoSuchFieldException {
        // Assert - verify field exists and is of correct type
        java.lang.reflect.Field field = PaymentRequestDto.class.getDeclaredField("email");
        assertEquals(String.class, field.getType());
    }
}
