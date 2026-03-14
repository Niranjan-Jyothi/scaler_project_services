package org.example.paymentservice.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class RazorpayConfigTest {

    @InjectMocks
    private RazorpayConfig razorpayConfig;

    @BeforeEach
    void setUp() throws Exception {
        // Set the razorpayId field using reflection
        Field razorpayIdField = RazorpayConfig.class.getDeclaredField("razorpayId");
        razorpayIdField.setAccessible(true);
        razorpayIdField.set(razorpayConfig, "rzp_test_key_id");

        // Set the razorpaySecret field using reflection
        Field razorpaySecretField = RazorpayConfig.class.getDeclaredField("razorpaySecret");
        razorpaySecretField.setAccessible(true);
        razorpaySecretField.set(razorpayConfig, "rzp_test_key_secret");
    }

    @Test
    void razorpayClient_CreatesClientSuccessfully() throws RazorpayException {
        // Act
        RazorpayClient client = razorpayConfig.razorpayClient();

        // Assert
        assertNotNull(client);
    }

    @Test
    void razorpayClient_ReturnsRazorpayClientInstance() throws RazorpayException {
        // Act
        RazorpayClient client = razorpayConfig.razorpayClient();

        // Assert
        assertTrue(client instanceof RazorpayClient);
    }

    @Test
    void razorpayConfig_HasRazorpayIdField() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpayId");

        // Assert
        assertNotNull(field);
        assertEquals(String.class, field.getType());
    }

    @Test
    void razorpayConfig_HasRazorpaySecretField() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpaySecret");

        // Assert
        assertNotNull(field);
        assertEquals(String.class, field.getType());
    }

    @Test
    void razorpayConfig_RazorpayIdFieldHasValueAnnotation() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpayId");
        boolean hasValueAnnotation = field.isAnnotationPresent(
                org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertTrue(hasValueAnnotation);
    }

    @Test
    void razorpayConfig_RazorpaySecretFieldHasValueAnnotation() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpaySecret");
        boolean hasValueAnnotation = field.isAnnotationPresent(
                org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertTrue(hasValueAnnotation);
    }

    @Test
    void razorpayConfig_RazorpayIdValueAnnotationHasCorrectProperty() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpayId");
        org.springframework.beans.factory.annotation.Value valueAnnotation =
                field.getAnnotation(org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertEquals("${razorpay.key.id}", valueAnnotation.value());
    }

    @Test
    void razorpayConfig_RazorpaySecretValueAnnotationHasCorrectProperty() throws NoSuchFieldException {
        // Act
        Field field = RazorpayConfig.class.getDeclaredField("razorpaySecret");
        org.springframework.beans.factory.annotation.Value valueAnnotation =
                field.getAnnotation(org.springframework.beans.factory.annotation.Value.class);

        // Assert
        assertEquals("${razorpay.key.secret}", valueAnnotation.value());
    }

    @Test
    void razorpayConfig_IsAnnotatedAsConfiguration() {
        // Assert
        assertTrue(RazorpayConfig.class.isAnnotationPresent(
                org.springframework.context.annotation.Configuration.class));
    }

    @Test
    void razorpayClient_MethodIsAnnotatedAsBean() throws NoSuchMethodException {
        // Act
        java.lang.reflect.Method method = RazorpayConfig.class.getMethod("razorpayClient");

        // Assert
        assertTrue(method.isAnnotationPresent(
                org.springframework.context.annotation.Bean.class));
    }

    @Test
    void razorpayClient_MethodThrowsRazorpayException() throws NoSuchMethodException {
        // Act
        java.lang.reflect.Method method = RazorpayConfig.class.getMethod("razorpayClient");
        Class<?>[] exceptionTypes = method.getExceptionTypes();

        // Assert
        assertEquals(1, exceptionTypes.length);
        assertEquals(RazorpayException.class, exceptionTypes[0]);
    }

    @Test
    void razorpayClient_CalledMultipleTimes_CreatesNewInstances() throws RazorpayException {
        // Act
        RazorpayClient client1 = razorpayConfig.razorpayClient();
        RazorpayClient client2 = razorpayConfig.razorpayClient();

        // Assert - each call creates a new instance (Bean scope would be singleton in Spring context)
        assertNotNull(client1);
        assertNotNull(client2);
        assertNotSame(client1, client2);
    }
}
