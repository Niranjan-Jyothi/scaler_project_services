package org.example.productcatalogservice.services;

import org.example.productcatalogservice.dtos.SortOrder;
import org.example.productcatalogservice.dtos.SortParam;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.repos.ProductRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JpaSearchServiceTest {

    @InjectMocks
    private JpaSearchService jpaSearchService;

    @Mock
    private ProductRepo productRepo;

    @Test
    void searchProducts_WithValidQuery_ReturnsPageOfProducts() {
        // Arrange
        String query = "laptop";
        Integer pageSize = 10;
        Integer pageNumber = 0;
        List<SortParam> sortParamList = new ArrayList<>();

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Laptop Pro");

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Laptop Basic");

        List<Product> products = List.of(product1, product2);
        Page<Product> productPage = new PageImpl<>(products);

        when(productRepo.findByName(eq(query), any(PageRequest.class))).thenReturn(productPage);

        // Act
        Page<Product> result = jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals("Laptop Pro", result.getContent().get(0).getName());
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_WithEmptyResult_ReturnsEmptyPage() {
        // Arrange
        String query = "nonexistent";
        Integer pageSize = 10;
        Integer pageNumber = 0;
        List<SortParam> sortParamList = new ArrayList<>();

        Page<Product> emptyPage = new PageImpl<>(new ArrayList<>());

        when(productRepo.findByName(eq(query), any(PageRequest.class))).thenReturn(emptyPage);

        // Act
        Page<Product> result = jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        assertNotNull(result);
        assertTrue(result.getContent().isEmpty());
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_WithPagination_UsesCorrectPageRequest() {
        // Arrange
        String query = "phone";
        Integer pageSize = 5;
        Integer pageNumber = 2;
        List<SortParam> sortParamList = new ArrayList<>();

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        ArgumentCaptor<PageRequest> pageRequestCaptor = ArgumentCaptor.forClass(PageRequest.class);
        when(productRepo.findByName(eq(query), pageRequestCaptor.capture())).thenReturn(productPage);

        // Act
        jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        PageRequest capturedPageRequest = pageRequestCaptor.getValue();
        assertEquals(2, capturedPageRequest.getPageNumber());
        assertEquals(5, capturedPageRequest.getPageSize());
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_AppliesDefaultSorting() {
        // Arrange
        String query = "tablet";
        Integer pageSize = 10;
        Integer pageNumber = 0;
        List<SortParam> sortParamList = new ArrayList<>();

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        ArgumentCaptor<PageRequest> pageRequestCaptor = ArgumentCaptor.forClass(PageRequest.class);
        when(productRepo.findByName(eq(query), pageRequestCaptor.capture())).thenReturn(productPage);

        // Act
        jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        PageRequest capturedPageRequest = pageRequestCaptor.getValue();
        Sort sort = capturedPageRequest.getSort();
        assertNotNull(sort);
        // The service applies category ascending and description descending
        assertTrue(sort.isSorted());
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_WithSortParams_IgnoresAndUsesDefaultSort() {
        // Arrange
        String query = "monitor";
        Integer pageSize = 10;
        Integer pageNumber = 0;

        SortParam sortParam = new SortParam();
        sortParam.setParamName("price");
        sortParam.setSortOrder(SortOrder.ASC);

        List<SortParam> sortParamList = new ArrayList<>();
        sortParamList.add(sortParam);

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(productRepo.findByName(eq(query), any(PageRequest.class))).thenReturn(productPage);

        // Act
        Page<Product> result = jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        assertNotNull(result);
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_WithMultipleSortParams_UsesDefaultSort() {
        // Arrange
        String query = "keyboard";
        Integer pageSize = 20;
        Integer pageNumber = 1;

        SortParam sortParam1 = new SortParam();
        sortParam1.setParamName("name");
        sortParam1.setSortOrder(SortOrder.ASC);

        SortParam sortParam2 = new SortParam();
        sortParam2.setParamName("price");
        sortParam2.setSortOrder(SortOrder.DESC);

        List<SortParam> sortParamList = new ArrayList<>();
        sortParamList.add(sortParam1);
        sortParamList.add(sortParam2);

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(productRepo.findByName(eq(query), any(PageRequest.class))).thenReturn(productPage);

        // Act
        Page<Product> result = jpaSearchService.searchProducts(query, pageSize, pageNumber, sortParamList);

        // Assert
        assertNotNull(result);
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }

    @Test
    void searchProducts_WithNullSortParamList_WorksCorrectly() {
        // Arrange
        String query = "mouse";
        Integer pageSize = 10;
        Integer pageNumber = 0;

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(productRepo.findByName(eq(query), any(PageRequest.class))).thenReturn(productPage);

        // Act
        Page<Product> result = jpaSearchService.searchProducts(query, pageSize, pageNumber, null);

        // Assert
        assertNotNull(result);
        verify(productRepo, times(1)).findByName(eq(query), any(PageRequest.class));
    }
}
