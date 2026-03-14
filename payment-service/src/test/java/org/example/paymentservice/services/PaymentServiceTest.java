package org.example.paymentservice.services;

import org.example.paymentservice.paymentgateway.IPaymentGateway;
import org.example.paymentservice.paymentgateway.PaymentGatewayChooserStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @Mock
    private PaymentGatewayChooserStrategy strategy;

    @Mock
    private IPaymentGateway paymentGateway;

    @InjectMocks
    private PaymentService paymentService;

    private Long amount;
    private String orderId;
    private String phoneNumber;
    private String name;
    private String email;

    @BeforeEach
    void setUp() {
        amount = 1000L;
        orderId = "ORDER123";
        phoneNumber = "+1234567890";
        name = "John Doe";
        email = "john@example.com";
    }

    @Test
    void getPaymentLink_Success_ReturnsPaymentLink() {
        // Arrange
        String expectedLink = "https://payment.example.com/link123";
        when(strategy.getBestPaymentGateway()).thenReturn(paymentGateway);
        when(paymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email))
                .thenReturn(expectedLink);

        // Act
        String result = paymentService.getPaymentLink(amount, orderId, phoneNumber, name, email);

        // Assert
        assertEquals(expectedLink, result);
        verify(strategy, times(1)).getBestPaymentGateway();
        verify(paymentGateway, times(1)).createPaymentLink(amount, orderId, phoneNumber, name, email);
    }

    @Test
    void getPaymentLink_StrategyThrowsException_PropagatesException() {
        // Arrange
        when(strategy.getBestPaymentGateway()).thenThrow(new RuntimeException("No gateway available"));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                paymentService.getPaymentLink(amount, orderId, phoneNumber, name, email));

        assertEquals("No gateway available", exception.getMessage());
        verify(strategy, times(1)).getBestPaymentGateway();
        verifyNoInteractions(paymentGateway);
    }

    @Test
    void getPaymentLink_PaymentGatewayThrowsException_PropagatesException() {
        // Arrange
        when(strategy.getBestPaymentGateway()).thenReturn(paymentGateway);
        when(paymentGateway.createPaymentLink(amount, orderId, phoneNumber, name, email))
                .thenThrow(new RuntimeException("Payment link creation failed"));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                paymentService.getPaymentLink(amount, orderId, phoneNumber, name, email));

        assertEquals("Payment link creation failed", exception.getMessage());
        verify(strategy, times(1)).getBestPaymentGateway();
        verify(paymentGateway, times(1)).createPaymentLink(amount, orderId, phoneNumber, name, email);
    }

    @Test
    void getPaymentLink_WithNullParameters_CallsGatewayWithNulls() {
        // Arrange
        String expectedLink = "https://payment.example.com/link456";
        when(strategy.getBestPaymentGateway()).thenReturn(paymentGateway);
        when(paymentGateway.createPaymentLink(null, null, null, null, null))
                .thenReturn(expectedLink);

        // Act
        String result = paymentService.getPaymentLink(null, null, null, null, null);

        // Assert
        assertEquals(expectedLink, result);
        verify(paymentGateway).createPaymentLink(null, null, null, null, null);
    }

    @Test
    void getPaymentLink_WithZeroAmount_ReturnsPaymentLink() {
        // Arrange
        Long zeroAmount = 0L;
        String expectedLink = "https://payment.example.com/zero";
        when(strategy.getBestPaymentGateway()).thenReturn(paymentGateway);
        when(paymentGateway.createPaymentLink(zeroAmount, orderId, phoneNumber, name, email))
                .thenReturn(expectedLink);

        // Act
        String result = paymentService.getPaymentLink(zeroAmount, orderId, phoneNumber, name, email);

        // Assert
        assertEquals(expectedLink, result);
    }
}
