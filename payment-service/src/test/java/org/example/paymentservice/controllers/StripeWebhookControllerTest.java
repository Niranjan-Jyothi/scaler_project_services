package org.example.paymentservice.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class StripeWebhookControllerTest {

    @InjectMocks
    private StripeWebhookController stripeWebhookController;

    @Test
    void listenToStripe_WithValidEvent_CompletesSuccessfully() {
        // Arrange
        String event = "{\"type\":\"payment_intent.succeeded\",\"data\":{\"object\":{\"id\":\"pi_123\"}}}";

        // Act & Assert - should not throw any exception
        assertDoesNotThrow(() -> stripeWebhookController.listenToStripe(event));
    }

    @Test
    void listenToStripe_WithEmptyEvent_CompletesSuccessfully() {
        // Arrange
        String event = "";

        // Act & Assert
        assertDoesNotThrow(() -> stripeWebhookController.listenToStripe(event));
    }

    @Test
    void listenToStripe_WithNullEvent_CompletesSuccessfully() {
        // Act & Assert
        assertDoesNotThrow(() -> stripeWebhookController.listenToStripe(null));
    }

    @Test
    void listenToStripe_WithComplexJsonEvent_CompletesSuccessfully() {
        // Arrange
        String event = "{\"id\":\"evt_123\",\"object\":\"event\",\"type\":\"checkout.session.completed\"}";

        // Act & Assert
        assertDoesNotThrow(() -> stripeWebhookController.listenToStripe(event));
    }

    @Test
    void listenToStripe_WithLargeEvent_CompletesSuccessfully() {
        // Arrange
        StringBuilder largeEvent = new StringBuilder("{\"data\":\"");
        for (int i = 0; i < 1000; i++) {
            largeEvent.append("x");
        }
        largeEvent.append("\"}");

        // Act & Assert
        assertDoesNotThrow(() -> stripeWebhookController.listenToStripe(largeEvent.toString()));
    }

    @Test
    void stripeWebhookController_IsAnnotatedAsRestController() {
        // Assert
        assertTrue(StripeWebhookController.class.isAnnotationPresent(
                org.springframework.web.bind.annotation.RestController.class));
    }

    @Test
    void stripeWebhookController_HasRequestMappingForStripeWebhook() {
        // Assert
        org.springframework.web.bind.annotation.RequestMapping annotation =
                StripeWebhookController.class.getAnnotation(
                        org.springframework.web.bind.annotation.RequestMapping.class);
        assertNotNull(annotation);
        assertEquals("/stripeWebhook", annotation.value()[0]);
    }

    @Test
    void listenToStripe_MethodHasPostMappingAnnotation() throws NoSuchMethodException {
        // Act
        Method method = StripeWebhookController.class.getMethod("listenToStripe", String.class);

        // Assert
        assertTrue(method.isAnnotationPresent(
                org.springframework.web.bind.annotation.PostMapping.class));
    }

    @Test
    void listenToStripe_MethodReturnsVoid() throws NoSuchMethodException {
        // Act
        Method method = StripeWebhookController.class.getMethod("listenToStripe", String.class);

        // Assert
        assertEquals(void.class, method.getReturnType());
    }
}
