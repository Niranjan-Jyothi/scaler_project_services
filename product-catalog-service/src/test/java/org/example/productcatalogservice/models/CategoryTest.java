package org.example.productcatalogservice.models;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CategoryTest {

    @Test
    void testNameGetterAndSetter() {
        // Arrange
        Category category = new Category();
        String name = "Electronics";

        // Act
        category.setName(name);

        // Assert
        assertEquals(name, category.getName());
    }

    @Test
    void testDescriptionGetterAndSetter() {
        // Arrange
        Category category = new Category();
        String description = "Electronic devices and accessories";

        // Act
        category.setDescription(description);

        // Assert
        assertEquals(description, category.getDescription());
    }

    @Test
    void testProductsGetterAndSetter() {
        // Arrange
        Category category = new Category();

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Laptop");

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Phone");

        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);

        // Act
        category.setProducts(products);

        // Assert
        assertNotNull(category.getProducts());
        assertEquals(2, category.getProducts().size());
        assertEquals("Laptop", category.getProducts().get(0).getName());
        assertEquals("Phone", category.getProducts().get(1).getName());
    }

    @Test
    void testEmptyProductsList() {
        // Arrange
        Category category = new Category();
        List<Product> products = new ArrayList<>();

        // Act
        category.setProducts(products);

        // Assert
        assertNotNull(category.getProducts());
        assertTrue(category.getProducts().isEmpty());
    }

    @Test
    void testNullProductsList() {
        // Arrange
        Category category = new Category();

        // Act
        category.setProducts(null);

        // Assert
        assertNull(category.getProducts());
    }

    @Test
    void testNullName() {
        // Arrange
        Category category = new Category();

        // Act
        category.setName(null);

        // Assert
        assertNull(category.getName());
    }

    @Test
    void testNullDescription() {
        // Arrange
        Category category = new Category();

        // Act
        category.setDescription(null);

        // Assert
        assertNull(category.getDescription());
    }

    @Test
    void testEmptyStringValues() {
        // Arrange
        Category category = new Category();

        // Act
        category.setName("");
        category.setDescription("");

        // Assert
        assertEquals("", category.getName());
        assertEquals("", category.getDescription());
    }

    @Test
    void testAllFieldsTogether() {
        // Arrange
        Category category = new Category();

        Product product = new Product();
        product.setId(1L);
        product.setName("Tablet");

        List<Product> products = new ArrayList<>();
        products.add(product);

        // Act
        category.setName("Electronics");
        category.setDescription("Electronic devices");
        category.setProducts(products);

        // Assert
        assertEquals("Electronics", category.getName());
        assertEquals("Electronic devices", category.getDescription());
        assertNotNull(category.getProducts());
        assertEquals(1, category.getProducts().size());
    }

    @Test
    void testAddingProductToList() {
        // Arrange
        Category category = new Category();
        List<Product> products = new ArrayList<>();
        category.setProducts(products);

        Product product = new Product();
        product.setId(1L);
        product.setName("Monitor");

        // Act
        category.getProducts().add(product);

        // Assert
        assertEquals(1, category.getProducts().size());
        assertEquals("Monitor", category.getProducts().get(0).getName());
    }

    @Test
    void testCategoryWithMultipleProducts() {
        // Arrange
        Category category = new Category();
        category.setName("Home Appliances");

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Refrigerator");
        product1.setPrice(799.99);

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Washing Machine");
        product2.setPrice(599.99);

        Product product3 = new Product();
        product3.setId(3L);
        product3.setName("Microwave");
        product3.setPrice(199.99);

        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);

        // Act
        category.setProducts(products);

        // Assert
        assertEquals(3, category.getProducts().size());
        assertEquals("Home Appliances", category.getName());
    }
}
