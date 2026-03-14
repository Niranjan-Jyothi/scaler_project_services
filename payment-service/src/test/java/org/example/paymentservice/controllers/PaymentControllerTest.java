package org.example.paymentservice.controllers;

import org.example.paymentservice.dtos.PaymentRequestDto;
import org.example.paymentservice.services.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentControllerTest {

    @Mock
    private PaymentService paymentService;

    @InjectMocks
    private PaymentController paymentController;

    private PaymentRequestDto paymentRequestDto;

    @BeforeEach
    void setUp() {
        paymentRequestDto = new PaymentRequestDto();
        paymentRequestDto.setAmount(10000L);
        paymentRequestDto.setOrderId("ORDER123");
        paymentRequestDto.setPhoneNumber("+1234567890");
        paymentRequestDto.setName("John Doe");
        paymentRequestDto.setEmail("john@example.com");
    }

    @Test
    void generatePaymentLink_Success_ReturnsPaymentLink() {
        // Arrange
        String expectedLink = "https://payment.example.com/link123";
        when(paymentService.getPaymentLink(
                paymentRequestDto.getAmount(),
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        )).thenReturn(expectedLink);

        // Act
        String result = paymentController.generatePaymentLink(paymentRequestDto);

        // Assert
        assertEquals(expectedLink, result);
        verify(paymentService, times(1)).getPaymentLink(
                paymentRequestDto.getAmount(),
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        );
    }

    @Test
    void generatePaymentLink_ServiceThrowsException_PropagatesException() {
        // Arrange
        when(paymentService.getPaymentLink(
                paymentRequestDto.getAmount(),
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        )).thenThrow(new RuntimeException("Payment service error"));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () ->
                paymentController.generatePaymentLink(paymentRequestDto));

        assertEquals("Payment service error", exception.getMessage());
    }

    @Test
    void generatePaymentLink_WithNullAmount_CallsServiceWithNull() {
        // Arrange
        paymentRequestDto.setAmount(null);
        String expectedLink = "https://payment.example.com/link456";
        when(paymentService.getPaymentLink(
                null,
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        )).thenReturn(expectedLink);

        // Act
        String result = paymentController.generatePaymentLink(paymentRequestDto);

        // Assert
        assertEquals(expectedLink, result);
    }

    @Test
    void generatePaymentLink_WithZeroAmount_Success() {
        // Arrange
        paymentRequestDto.setAmount(0L);
        String expectedLink = "https://payment.example.com/zero";
        when(paymentService.getPaymentLink(
                0L,
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        )).thenReturn(expectedLink);

        // Act
        String result = paymentController.generatePaymentLink(paymentRequestDto);

        // Assert
        assertEquals(expectedLink, result);
    }

    @Test
    void generatePaymentLink_WithLargeAmount_Success() {
        // Arrange
        paymentRequestDto.setAmount(Long.MAX_VALUE);
        String expectedLink = "https://payment.example.com/large";
        when(paymentService.getPaymentLink(
                Long.MAX_VALUE,
                paymentRequestDto.getOrderId(),
                paymentRequestDto.getPhoneNumber(),
                paymentRequestDto.getName(),
                paymentRequestDto.getEmail()
        )).thenReturn(expectedLink);

        // Act
        String result = paymentController.generatePaymentLink(paymentRequestDto);

        // Assert
        assertEquals(expectedLink, result);
    }

    @Test
    void generatePaymentLink_VerifiesCorrectParameterOrder() {
        // Arrange
        String expectedLink = "https://payment.example.com/link";
        when(paymentService.getPaymentLink(
                eq(10000L),
                eq("ORDER123"),
                eq("+1234567890"),
                eq("John Doe"),
                eq("john@example.com")
        )).thenReturn(expectedLink);

        // Act
        String result = paymentController.generatePaymentLink(paymentRequestDto);

        // Assert
        assertEquals(expectedLink, result);
        verify(paymentService).getPaymentLink(
                eq(10000L),
                eq("ORDER123"),
                eq("+1234567890"),
                eq("John Doe"),
                eq("john@example.com")
        );
    }

    @Test
    void paymentController_IsAnnotatedAsRestController() {
        // Assert
        assertTrue(PaymentController.class.isAnnotationPresent(
                org.springframework.web.bind.annotation.RestController.class));
    }

    @Test
    void paymentController_HasRequestMappingForPayment() {
        // Assert
        org.springframework.web.bind.annotation.RequestMapping annotation =
                PaymentController.class.getAnnotation(
                        org.springframework.web.bind.annotation.RequestMapping.class);
        assertNotNull(annotation);
        assertEquals("/payment", annotation.value()[0]);
    }
}
