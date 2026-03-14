package org.example.productcatalogservice.models;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class BaseModelTest {

    // Concrete subclass for testing the abstract BaseModel
    private static class TestModel extends BaseModel {
    }

    @Test
    void testIdGetterAndSetter() {
        // Arrange
        TestModel model = new TestModel();
        Long id = 1L;

        // Act
        model.setId(id);

        // Assert
        assertEquals(id, model.getId());
    }

    @Test
    void testCreatedAtGetterAndSetter() {
        // Arrange
        TestModel model = new TestModel();
        Date createdAt = new Date();

        // Act
        model.setCreatedAt(createdAt);

        // Assert
        assertEquals(createdAt, model.getCreatedAt());
    }

    @Test
    void testLastUpdatedAtGetterAndSetter() {
        // Arrange
        TestModel model = new TestModel();
        Date lastUpdatedAt = new Date();

        // Act
        model.setLastUpdatedAt(lastUpdatedAt);

        // Assert
        assertEquals(lastUpdatedAt, model.getLastUpdatedAt());
    }

    @Test
    void testStateGetterAndSetter() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setState(State.DELETED);

        // Assert
        assertEquals(State.DELETED, model.getState());
    }

    @Test
    void testStateSetToActive() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setState(State.ACTIVE);

        // Assert
        assertEquals(State.ACTIVE, model.getState());
    }

    @Test
    void testDefaultConstructorSetsState() {
        // Act
        TestModel model = new TestModel();

        // Assert
        assertEquals(State.ACTIVE, model.getState());
    }

    @Test
    void testDefaultConstructorSetsCreatedAt() {
        // Arrange
        Date before = new Date();

        // Act
        TestModel model = new TestModel();

        // Assert
        assertNotNull(model.getCreatedAt());
        assertTrue(model.getCreatedAt().getTime() >= before.getTime());
    }

    @Test
    void testDefaultConstructorSetsLastUpdatedAt() {
        // Arrange
        Date before = new Date();

        // Act
        TestModel model = new TestModel();

        // Assert
        assertNotNull(model.getLastUpdatedAt());
        assertTrue(model.getLastUpdatedAt().getTime() >= before.getTime());
    }

    @Test
    void testNullId() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setId(null);

        // Assert
        assertNull(model.getId());
    }

    @Test
    void testNullCreatedAt() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setCreatedAt(null);

        // Assert
        assertNull(model.getCreatedAt());
    }

    @Test
    void testNullLastUpdatedAt() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setLastUpdatedAt(null);

        // Assert
        assertNull(model.getLastUpdatedAt());
    }

    @Test
    void testNullState() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setState(null);

        // Assert
        assertNull(model.getState());
    }

    @Test
    void testAllFieldsTogether() {
        // Arrange
        TestModel model = new TestModel();
        Long id = 100L;
        Date createdAt = new Date(System.currentTimeMillis() - 10000);
        Date lastUpdatedAt = new Date();

        // Act
        model.setId(id);
        model.setCreatedAt(createdAt);
        model.setLastUpdatedAt(lastUpdatedAt);
        model.setState(State.ACTIVE);

        // Assert
        assertEquals(id, model.getId());
        assertEquals(createdAt, model.getCreatedAt());
        assertEquals(lastUpdatedAt, model.getLastUpdatedAt());
        assertEquals(State.ACTIVE, model.getState());
    }

    @Test
    void testDifferentDatesForCreatedAndUpdated() {
        // Arrange
        TestModel model = new TestModel();
        Date createdAt = new Date(System.currentTimeMillis() - 86400000); // 1 day ago
        Date lastUpdatedAt = new Date();

        // Act
        model.setCreatedAt(createdAt);
        model.setLastUpdatedAt(lastUpdatedAt);

        // Assert
        assertTrue(model.getLastUpdatedAt().after(model.getCreatedAt()));
    }

    @Test
    void testZeroId() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setId(0L);

        // Assert
        assertEquals(0L, model.getId());
    }

    @Test
    void testNegativeId() {
        // Arrange
        TestModel model = new TestModel();

        // Act
        model.setId(-1L);

        // Assert
        assertEquals(-1L, model.getId());
    }

    @Test
    void testLargeId() {
        // Arrange
        TestModel model = new TestModel();
        Long largeId = Long.MAX_VALUE;

        // Act
        model.setId(largeId);

        // Assert
        assertEquals(largeId, model.getId());
    }

    @Test
    void testProductExtendsBaseModel() {
        // Arrange
        Product product = new Product();
        Long id = 1L;
        Date createdAt = new Date();

        // Act
        product.setId(id);
        product.setCreatedAt(createdAt);
        product.setState(State.ACTIVE);

        // Assert
        assertEquals(id, product.getId());
        assertEquals(createdAt, product.getCreatedAt());
        assertEquals(State.ACTIVE, product.getState());
    }

    @Test
    void testCategoryExtendsBaseModel() {
        // Arrange
        Category category = new Category();
        Long id = 1L;
        Date lastUpdatedAt = new Date();

        // Act
        category.setId(id);
        category.setLastUpdatedAt(lastUpdatedAt);
        category.setState(State.DELETED);

        // Assert
        assertEquals(id, category.getId());
        assertEquals(lastUpdatedAt, category.getLastUpdatedAt());
        assertEquals(State.DELETED, category.getState());
    }
}
