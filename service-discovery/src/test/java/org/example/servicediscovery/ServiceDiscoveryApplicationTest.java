package org.example.servicediscovery;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ServiceDiscoveryApplication.
 * Tests verify the application class structure and annotations.
 */
class ServiceDiscoveryApplicationTest {

    /**
     * Test that the application class can be instantiated.
     */
    @Test
    void applicationClassExists() {
        ServiceDiscoveryApplication app = new ServiceDiscoveryApplication();
        assertNotNull(app);
    }

    /**
     * Test that the class has @SpringBootApplication annotation.
     */
    @Test
    void classHasSpringBootApplicationAnnotation() {
        boolean hasAnnotation = ServiceDiscoveryApplication.class
                .isAnnotationPresent(SpringBootApplication.class);
        assertTrue(hasAnnotation, "Class should have @SpringBootApplication annotation");
    }

    /**
     * Test that the class has @EnableEurekaServer annotation.
     */
    @Test
    void classHasEnableEurekaServerAnnotation() {
        boolean hasAnnotation = ServiceDiscoveryApplication.class
                .isAnnotationPresent(EnableEurekaServer.class);
        assertTrue(hasAnnotation, "Class should have @EnableEurekaServer annotation");
    }

    /**
     * Test that main method exists and is accessible.
     */
    @Test
    void mainMethodExists() throws NoSuchMethodException {
        // Verify main method exists with correct signature
        var mainMethod = ServiceDiscoveryApplication.class
                .getDeclaredMethod("main", String[].class);
        assertNotNull(mainMethod);
        assertTrue(java.lang.reflect.Modifier.isStatic(mainMethod.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(mainMethod.getModifiers()));
    }

    /**
     * Test that main method has void return type.
     */
    @Test
    void mainMethodHasVoidReturnType() throws NoSuchMethodException {
        var mainMethod = ServiceDiscoveryApplication.class
                .getDeclaredMethod("main", String[].class);
        assertEquals(void.class, mainMethod.getReturnType());
    }
}
