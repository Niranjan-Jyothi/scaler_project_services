package org.example.paymentservice.paymentgateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class StripePaymentGatewayTest {

    @InjectMocks
    private StripePaymentGateway stripePaymentGateway;

    @Test
    void stripePaymentGateway_ImplementsIPaymentGateway() {
        // Assert
        assertTrue(stripePaymentGateway instanceof IPaymentGateway);
    }

    @Test
    void stripePaymentGateway_HasCreatePaymentLinkMethod() throws NoSuchMethodException {
        // Act
        Method method = StripePaymentGateway.class.getMethod(
                "createPaymentLink",
                Long.class,
                String.class,
                String.class,
                String.class,
                String.class
        );

        // Assert
        assertNotNull(method);
        assertEquals(String.class, method.getReturnType());
        assertEquals(5, method.getParameterCount());
    }

    @Test
    void stripePaymentGateway_HasStripeApiKeyField() throws NoSuchFieldException {
        // Act
        Field field = StripePaymentGateway.class.getDeclaredField("stripeApiKey");

        // Assert
        assertNotNull(field);
        assertEquals(String.class, field.getType());
    }

    @Test
    void stripePaymentGateway_StripeApiKeyFieldIsPrivate() throws NoSuchFieldException {
        // Act
        Field field = StripePaymentGateway.class.getDeclaredField("stripeApiKey");

        // Assert
        assertTrue(java.lang.reflect.Modifier.isPrivate(field.getModifiers()));
    }

    @Test
    void stripePaymentGateway_HasGetPriceMethod() throws NoSuchMethodException {
        // Act
        Method method = StripePaymentGateway.class.getDeclaredMethod("getPrice", Long.class);

        // Assert
        assertNotNull(method);
        assertTrue(java.lang.reflect.Modifier.isPrivate(method.getModifiers()));
    }

    @Test
    void stripePaymentGateway_CreatePaymentLinkMethodSignatureCorrect() throws NoSuchMethodException {
        // Act
        Method method = StripePaymentGateway.class.getMethod(
                "createPaymentLink",
                Long.class,
                String.class,
                String.class,
                String.class,
                String.class
        );

        // Assert - verify parameter types in order
        Class<?>[] paramTypes = method.getParameterTypes();
        assertEquals(Long.class, paramTypes[0]); // amount
        assertEquals(String.class, paramTypes[1]); // orderId
        assertEquals(String.class, paramTypes[2]); // phoneNumber
        assertEquals(String.class, paramTypes[3]); // name
        assertEquals(String.class, paramTypes[4]); // email
    }

    @Test
    void stripePaymentGateway_CanBeInstantiated() {
        // Act
        StripePaymentGateway gateway = new StripePaymentGateway();

        // Assert
        assertNotNull(gateway);
    }

    @Test
    void stripePaymentGateway_IsAnnotatedAsComponent() {
        // Act
        boolean hasComponentAnnotation = StripePaymentGateway.class
                .isAnnotationPresent(org.springframework.stereotype.Component.class);

        // Assert
        assertTrue(hasComponentAnnotation);
    }

    @Test
    void stripePaymentGateway_StripeApiKeyHasValueAnnotation() throws NoSuchFieldException {
        // Act
        Field field = StripePaymentGateway.class.getDeclaredField("stripeApiKey");
        boolean hasValueAnnotation = field.isAnnotationPresent(
                org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertTrue(hasValueAnnotation);
    }

    @Test
    void stripePaymentGateway_StripeApiKeyValueAnnotationHasCorrectProperty() throws NoSuchFieldException {
        // Act
        Field field = StripePaymentGateway.class.getDeclaredField("stripeApiKey");
        org.springframework.beans.factory.annotation.Value valueAnnotation =
                field.getAnnotation(org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertEquals("${stripe.api.key}", valueAnnotation.value());
    }
}
