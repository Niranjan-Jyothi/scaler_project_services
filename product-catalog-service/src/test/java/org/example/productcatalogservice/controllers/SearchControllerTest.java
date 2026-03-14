package org.example.productcatalogservice.controllers;

import org.example.productcatalogservice.dtos.SearchRequestDto;
import org.example.productcatalogservice.dtos.SortOrder;
import org.example.productcatalogservice.dtos.SortParam;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.services.ISearchService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchControllerTest {

    @InjectMocks
    private SearchController searchController;

    @Mock
    private ISearchService searchService;

    @Test
    void searchProducts_WithValidRequest_ReturnsPageOfProducts() {
        // Arrange
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        searchRequestDto.setQuery("laptop");
        searchRequestDto.setPageSize(10);
        searchRequestDto.setPageNumber(0);
        searchRequestDto.setSortParamList(new ArrayList<>());

        Product product1 = new Product();
        product1.setId(1L);
        product1.setName("Laptop Pro");

        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Laptop Basic");

        List<Product> products = List.of(product1, product2);
        Page<Product> productPage = new PageImpl<>(products);

        when(searchService.searchProducts(
                searchRequestDto.getQuery(),
                searchRequestDto.getPageSize(),
                searchRequestDto.getPageNumber(),
                searchRequestDto.getSortParamList()
        )).thenReturn(productPage);

        // Act
        Page<Product> result = searchController.searchProducts(searchRequestDto);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.getContent().size());
        assertEquals("Laptop Pro", result.getContent().get(0).getName());
        assertEquals("Laptop Basic", result.getContent().get(1).getName());
        verify(searchService, times(1)).searchProducts(
                searchRequestDto.getQuery(),
                searchRequestDto.getPageSize(),
                searchRequestDto.getPageNumber(),
                searchRequestDto.getSortParamList()
        );
    }

    @Test
    void searchProducts_WithEmptyResult_ReturnsEmptyPage() {
        // Arrange
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        searchRequestDto.setQuery("nonexistent");
        searchRequestDto.setPageSize(10);
        searchRequestDto.setPageNumber(0);

        Page<Product> emptyPage = new PageImpl<>(new ArrayList<>());

        when(searchService.searchProducts(
                searchRequestDto.getQuery(),
                searchRequestDto.getPageSize(),
                searchRequestDto.getPageNumber(),
                searchRequestDto.getSortParamList()
        )).thenReturn(emptyPage);

        // Act
        Page<Product> result = searchController.searchProducts(searchRequestDto);

        // Assert
        assertNotNull(result);
        assertTrue(result.getContent().isEmpty());
        verify(searchService, times(1)).searchProducts(
                searchRequestDto.getQuery(),
                searchRequestDto.getPageSize(),
                searchRequestDto.getPageNumber(),
                searchRequestDto.getSortParamList()
        );
    }

    @Test
    void searchProducts_WithSortParams_PassesSortParamsToService() {
        // Arrange
        SortParam sortParam = new SortParam();
        sortParam.setParamName("price");
        sortParam.setSortOrder(SortOrder.ASC);

        List<SortParam> sortParams = new ArrayList<>();
        sortParams.add(sortParam);

        SearchRequestDto searchRequestDto = new SearchRequestDto();
        searchRequestDto.setQuery("phone");
        searchRequestDto.setPageSize(5);
        searchRequestDto.setPageNumber(1);
        searchRequestDto.setSortParamList(sortParams);

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(searchService.searchProducts(
                "phone",
                5,
                1,
                sortParams
        )).thenReturn(productPage);

        // Act
        Page<Product> result = searchController.searchProducts(searchRequestDto);

        // Assert
        assertNotNull(result);
        verify(searchService, times(1)).searchProducts("phone", 5, 1, sortParams);
    }

    @Test
    void searchProducts_WithNullQuery_CallsServiceWithNull() {
        // Arrange
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        searchRequestDto.setQuery(null);
        searchRequestDto.setPageSize(10);
        searchRequestDto.setPageNumber(0);

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(searchService.searchProducts(
                null,
                10,
                0,
                searchRequestDto.getSortParamList()
        )).thenReturn(productPage);

        // Act
        Page<Product> result = searchController.searchProducts(searchRequestDto);

        // Assert
        assertNotNull(result);
        verify(searchService, times(1)).searchProducts(
                null,
                10,
                0,
                searchRequestDto.getSortParamList()
        );
    }

    @Test
    void searchProducts_WithMultipleSortParams_PassesAllToService() {
        // Arrange
        SortParam sortParam1 = new SortParam();
        sortParam1.setParamName("name");
        sortParam1.setSortOrder(SortOrder.ASC);

        SortParam sortParam2 = new SortParam();
        sortParam2.setParamName("price");
        sortParam2.setSortOrder(SortOrder.DESC);

        List<SortParam> sortParams = new ArrayList<>();
        sortParams.add(sortParam1);
        sortParams.add(sortParam2);

        SearchRequestDto searchRequestDto = new SearchRequestDto();
        searchRequestDto.setQuery("tablet");
        searchRequestDto.setPageSize(20);
        searchRequestDto.setPageNumber(2);
        searchRequestDto.setSortParamList(sortParams);

        Page<Product> productPage = new PageImpl<>(new ArrayList<>());

        when(searchService.searchProducts(
                "tablet",
                20,
                2,
                sortParams
        )).thenReturn(productPage);

        // Act
        Page<Product> result = searchController.searchProducts(searchRequestDto);

        // Assert
        assertNotNull(result);
        verify(searchService, times(1)).searchProducts("tablet", 20, 2, sortParams);
    }
}
