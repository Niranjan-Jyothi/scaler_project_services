package org.example.productcatalogservice.controllers;

import org.example.productcatalogservice.dtos.ProductDto;
import org.example.productcatalogservice.exceptions.ProductNotFoundException;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @InjectMocks
    private ProductController productController;

    @Mock
    private IProductService productService;

    @Test
    public void TestGetProductById_WithValidId_ReturnProductSuccessfully()
    {
        //Arrange
        Long id = 2L;
        Product product = new Product();
        product.setId(id);
        product.setName("Iphone");
        product.setPrice(100000D);
        when(productService.getProductById(id)).thenReturn(product);

        //Act
        ResponseEntity<ProductDto> productDtoResponseEntity =
                productController.getProductById(id);

        //Assert
        assertNotNull(productDtoResponseEntity);
        assertNotNull(productDtoResponseEntity.getBody());
        assertEquals(id, productDtoResponseEntity.getBody().getId());
        assertEquals("Iphone", productDtoResponseEntity.getBody().getName());
        assertEquals(100000D, productDtoResponseEntity.getBody().getPrice());
        assertEquals(HttpStatus.OK, productDtoResponseEntity.getStatusCode());
        assertNull(productDtoResponseEntity.getBody().getCategory());
        verify(productService,times(1)).getProductById(id);
    }

    @Test
    public void Test_GetProductById_WithNegativeId_ResultsInIllegalArgumentException()
    {
        //Arrange
        Long id = -1L;

        //Act and Assert

        Exception exception = assertThrows(IllegalArgumentException.class,
                ()-> productController.getProductById(id));

        assertEquals("Invalid Id", exception.getMessage());
        verify(productService,times(0)).getProductById(id);
    }

    @Test
    public void Test_GetProductById_WhereProductServiceThrowsRuntimeException_ResultsInRuntimeException() {
        //Arrange
        Long id = 100L;
        when(productService.getProductById(id)).thenThrow(RuntimeException.class);

        //Act & Assert
        assertThrows(RuntimeException.class,
                () -> productController.getProductById(id));
    }
}