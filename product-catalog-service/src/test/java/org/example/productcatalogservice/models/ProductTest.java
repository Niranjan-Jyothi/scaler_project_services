package org.example.productcatalogservice.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testNameGetterAndSetter() {
        // Arrange
        Product product = new Product();
        String name = "Test Product";

        // Act
        product.setName(name);

        // Assert
        assertEquals(name, product.getName());
    }

    @Test
    void testDescriptionGetterAndSetter() {
        // Arrange
        Product product = new Product();
        String description = "This is a test product description";

        // Act
        product.setDescription(description);

        // Assert
        assertEquals(description, product.getDescription());
    }

    @Test
    void testPriceGetterAndSetter() {
        // Arrange
        Product product = new Product();
        Double price = 199.99;

        // Act
        product.setPrice(price);

        // Assert
        assertEquals(price, product.getPrice());
    }

    @Test
    void testImageUrlGetterAndSetter() {
        // Arrange
        Product product = new Product();
        String imageUrl = "https://example.com/image.jpg";

        // Act
        product.setImageUrl(imageUrl);

        // Assert
        assertEquals(imageUrl, product.getImageUrl());
    }

    @Test
    void testCategoryGetterAndSetter() {
        // Arrange
        Product product = new Product();
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        // Act
        product.setCategory(category);

        // Assert
        assertNotNull(product.getCategory());
        assertEquals(1L, product.getCategory().getId());
        assertEquals("Electronics", product.getCategory().getName());
    }

    @Test
    void testIsPrimeGetterAndSetter() {
        // Arrange
        Product product = new Product();

        // Act
        product.setIsPrime(true);

        // Assert
        assertTrue(product.getIsPrime());
    }

    @Test
    void testIsPrime_SetToFalse() {
        // Arrange
        Product product = new Product();

        // Act
        product.setIsPrime(false);

        // Assert
        assertFalse(product.getIsPrime());
    }

    @Test
    void testCommissionGetterAndSetter() {
        // Arrange
        Product product = new Product();
        Long commission = 500L;

        // Act
        product.setCommission(commission);

        // Assert
        assertEquals(commission, product.getCommission());
    }

    @Test
    void testAllFieldsTogether() {
        // Arrange
        Product product = new Product();
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        // Act
        product.setName("Laptop");
        product.setDescription("High-performance laptop");
        product.setPrice(1299.99);
        product.setImageUrl("https://example.com/laptop.jpg");
        product.setCategory(category);
        product.setIsPrime(true);
        product.setCommission(100L);

        // Assert
        assertEquals("Laptop", product.getName());
        assertEquals("High-performance laptop", product.getDescription());
        assertEquals(1299.99, product.getPrice());
        assertEquals("https://example.com/laptop.jpg", product.getImageUrl());
        assertNotNull(product.getCategory());
        assertEquals("Electronics", product.getCategory().getName());
        assertTrue(product.getIsPrime());
        assertEquals(100L, product.getCommission());
    }

    @Test
    void testNullValues() {
        // Arrange
        Product product = new Product();

        // Act
        product.setName(null);
        product.setDescription(null);
        product.setPrice(null);
        product.setImageUrl(null);
        product.setCategory(null);
        product.setIsPrime(null);
        product.setCommission(null);

        // Assert
        assertNull(product.getName());
        assertNull(product.getDescription());
        assertNull(product.getPrice());
        assertNull(product.getImageUrl());
        assertNull(product.getCategory());
        assertNull(product.getIsPrime());
        assertNull(product.getCommission());
    }

    @Test
    void testZeroPrice() {
        // Arrange
        Product product = new Product();

        // Act
        product.setPrice(0.0);

        // Assert
        assertEquals(0.0, product.getPrice());
    }

    @Test
    void testNegativePrice() {
        // Arrange
        Product product = new Product();

        // Act
        product.setPrice(-10.0);

        // Assert
        assertEquals(-10.0, product.getPrice());
    }

    @Test
    void testZeroCommission() {
        // Arrange
        Product product = new Product();

        // Act
        product.setCommission(0L);

        // Assert
        assertEquals(0L, product.getCommission());
    }

    @Test
    void testEmptyStringValues() {
        // Arrange
        Product product = new Product();

        // Act
        product.setName("");
        product.setDescription("");
        product.setImageUrl("");

        // Assert
        assertEquals("", product.getName());
        assertEquals("", product.getDescription());
        assertEquals("", product.getImageUrl());
    }
}
