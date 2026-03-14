package org.example.productcatalogservice.services;

import org.example.productcatalogservice.dtos.UserDto;
import org.example.productcatalogservice.models.Category;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.repos.ProductRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StorageProductServiceTest {

    @InjectMocks
    private StorageProductService storageProductService;

    @Mock
    private ProductRepo productRepo;

    @Mock
    private RestTemplate restTemplate;

    // ==================== getProductById Tests ====================

    @Test
    void getProductById_WithExistingId_ReturnsProduct() {
        // Arrange
        Long id = 1L;
        Product product = new Product();
        product.setId(id);
        product.setName("Test Product");
        product.setPrice(100.0);

        when(productRepo.findById(id)).thenReturn(Optional.of(product));

        // Act
        Product result = storageProductService.getProductById(id);

        // Assert
        assertNotNull(result);
        assertEquals(id, result.getId());
        assertEquals("Test Product", result.getName());
        assertEquals(100.0, result.getPrice());
        verify(productRepo, times(1)).findById(id);
    }

    @Test
    void getProductById_WithNonExistingId_ReturnsNull() {
        // Arrange
        Long id = 999L;
        when(productRepo.findById(id)).thenReturn(Optional.empty());

        // Act
        Product result = storageProductService.getProductById(id);

        // Assert
        assertNull(result);
        verify(productRepo, times(1)).findById(id);
    }

    // ==================== getAllProducts Tests ====================

    @Test
    void getAllProducts_ReturnsListOfProducts() {
        // Arrange
        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Product 1");

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Product 2");

        List<Product> productList = new ArrayList<>();
        productList.add(product1);
        productList.add(product2);

        when(productRepo.findAll()).thenReturn(productList);

        // Act
        List<Product> result = storageProductService.getAllProducts();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Product 1", result.get(0).getName());
        assertEquals("Product 2", result.get(1).getName());
        verify(productRepo, times(1)).findAll();
    }

    @Test
    void getAllProducts_WhenEmpty_ReturnsEmptyList() {
        // Arrange
        when(productRepo.findAll()).thenReturn(new ArrayList<>());

        // Act
        List<Product> result = storageProductService.getAllProducts();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productRepo, times(1)).findAll();
    }

    // ==================== createProduct Tests ====================

    @Test
    void createProduct_SavesAndReturnsProduct() {
        // Arrange
        Product product = new Product();
        product.setName("New Product");
        product.setPrice(50.0);

        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("New Product");
        savedProduct.setPrice(50.0);

        when(productRepo.save(product)).thenReturn(savedProduct);

        // Act
        Product result = storageProductService.createProduct(product);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("New Product", result.getName());
        verify(productRepo, times(1)).save(product);
    }

    @Test
    void createProduct_WithCategory_SavesProductWithCategory() {
        // Arrange
        Category category = new Category();
        category.setId(1L);
        category.setName("Electronics");

        Product product = new Product();
        product.setName("Laptop");
        product.setPrice(1000.0);
        product.setCategory(category);

        Product savedProduct = new Product();
        savedProduct.setId(1L);
        savedProduct.setName("Laptop");
        savedProduct.setPrice(1000.0);
        savedProduct.setCategory(category);

        when(productRepo.save(product)).thenReturn(savedProduct);

        // Act
        Product result = storageProductService.createProduct(product);

        // Assert
        assertNotNull(result);
        assertNotNull(result.getCategory());
        assertEquals("Electronics", result.getCategory().getName());
        verify(productRepo, times(1)).save(product);
    }

    // ==================== deleteProduct Tests ====================

    @Test
    void deleteProduct_CallsDeleteById() {
        // Arrange
        Long id = 1L;
        doNothing().when(productRepo).deleteById(id);

        // Act
        storageProductService.deleteProduct(id);

        // Assert
        verify(productRepo, times(1)).deleteById(id);
    }

    // ==================== replaceProduct Tests ====================

    @Test
    void replaceProduct_WithExistingId_ReplacesAndReturnsProduct() {
        // Arrange
        Long id = 1L;
        Product existingProduct = new Product();
        existingProduct.setId(id);
        existingProduct.setName("Old Product");
        existingProduct.setPrice(100.0);

        Product inputProduct = new Product();
        inputProduct.setName("Updated Product");
        inputProduct.setPrice(200.0);
        inputProduct.setDescription("Updated Description");

        Product savedProduct = new Product();
        savedProduct.setId(id);
        savedProduct.setName("Updated Product");
        savedProduct.setPrice(200.0);
        savedProduct.setDescription("Updated Description");

        when(productRepo.findById(id)).thenReturn(Optional.of(existingProduct));
        when(productRepo.save(inputProduct)).thenReturn(savedProduct);

        // Act
        Product result = storageProductService.replaceProduct(id, inputProduct);

        // Assert
        assertNotNull(result);
        assertEquals(id, result.getId());
        assertEquals("Updated Product", result.getName());
        assertEquals(200.0, result.getPrice());
        verify(productRepo, times(1)).findById(id);
        verify(productRepo, times(1)).save(inputProduct);
    }

    @Test
    void replaceProduct_WithNonExistingId_ReturnsNull() {
        // Arrange
        Long id = 999L;
        Product inputProduct = new Product();
        inputProduct.setName("Updated Product");

        when(productRepo.findById(id)).thenReturn(Optional.empty());

        // Act
        Product result = storageProductService.replaceProduct(id, inputProduct);

        // Assert
        assertNull(result);
        verify(productRepo, times(1)).findById(id);
        verify(productRepo, never()).save(any());
    }

    // ==================== getProductBasedOnUserScope Tests ====================

    @Test
    void getProductBasedOnUserScope_WithValidProductAndUser_ReturnsProduct() {
        // Arrange
        Long productId = 1L;
        Long userId = 100L;

        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");

        UserDto userDto = new UserDto();
        userDto.setId(userId);
        userDto.setEmail("user@example.com");
        userDto.setName("Test User");

        when(productRepo.findById(productId)).thenReturn(Optional.of(product));
        when(restTemplate.getForEntity("http://userservice/users/{userId}", UserDto.class, userId))
                .thenReturn(new ResponseEntity<>(userDto, HttpStatus.OK));

        // Act
        Product result = storageProductService.getProductBasedOnUserScope(productId, userId);

        // Assert
        assertNotNull(result);
        assertEquals(productId, result.getId());
        assertEquals("Test Product", result.getName());
        verify(productRepo, times(1)).findById(productId);
        verify(restTemplate, times(1)).getForEntity("http://userservice/users/{userId}", UserDto.class, userId);
    }

    @Test
    void getProductBasedOnUserScope_WithNonExistingProduct_ReturnsNull() {
        // Arrange
        Long productId = 999L;
        Long userId = 100L;

        when(productRepo.findById(productId)).thenReturn(Optional.empty());

        // Act
        Product result = storageProductService.getProductBasedOnUserScope(productId, userId);

        // Assert
        assertNull(result);
        verify(productRepo, times(1)).findById(productId);
        verify(restTemplate, never()).getForEntity(anyString(), eq(UserDto.class), anyLong());
    }

    @Test
    void getProductBasedOnUserScope_WithNullUserDto_ReturnsNull() {
        // Arrange
        Long productId = 1L;
        Long userId = 100L;

        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");

        when(productRepo.findById(productId)).thenReturn(Optional.of(product));
        when(restTemplate.getForEntity("http://userservice/users/{userId}", UserDto.class, userId))
                .thenReturn(new ResponseEntity<>(null, HttpStatus.OK));

        // Act
        Product result = storageProductService.getProductBasedOnUserScope(productId, userId);

        // Assert
        assertNull(result);
        verify(productRepo, times(1)).findById(productId);
        verify(restTemplate, times(1)).getForEntity("http://userservice/users/{userId}", UserDto.class, userId);
    }

    @Test
    void getProductBasedOnUserScope_WithValidUserAndProduct_LogsEmail() {
        // Arrange
        Long productId = 1L;
        Long userId = 100L;

        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");

        UserDto userDto = new UserDto();
        userDto.setId(userId);
        userDto.setEmail("test@email.com");

        when(productRepo.findById(productId)).thenReturn(Optional.of(product));
        when(restTemplate.getForEntity("http://userservice/users/{userId}", UserDto.class, userId))
                .thenReturn(new ResponseEntity<>(userDto, HttpStatus.OK));

        // Act
        Product result = storageProductService.getProductBasedOnUserScope(productId, userId);

        // Assert
        assertNotNull(result);
        verify(restTemplate, times(1)).getForEntity("http://userservice/users/{userId}", UserDto.class, userId);
    }
}
