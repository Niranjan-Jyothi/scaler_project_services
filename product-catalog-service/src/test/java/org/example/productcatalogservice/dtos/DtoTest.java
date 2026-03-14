package org.example.productcatalogservice.dtos;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DtoTest {

    // ==================== ProductDto Tests ====================

    @Test
    void productDto_IdGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        Long id = 1L;

        productDto.setId(id);

        assertEquals(id, productDto.getId());
    }

    @Test
    void productDto_NameGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        String name = "Test Product";

        productDto.setName(name);

        assertEquals(name, productDto.getName());
    }

    @Test
    void productDto_DescriptionGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        String description = "Test Description";

        productDto.setDescription(description);

        assertEquals(description, productDto.getDescription());
    }

    @Test
    void productDto_ImageUrlGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        String imageUrl = "https://example.com/image.jpg";

        productDto.setImageUrl(imageUrl);

        assertEquals(imageUrl, productDto.getImageUrl());
    }

    @Test
    void productDto_PriceGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        Double price = 99.99;

        productDto.setPrice(price);

        assertEquals(price, productDto.getPrice());
    }

    @Test
    void productDto_CategoryGetterAndSetter() {
        ProductDto productDto = new ProductDto();
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);
        categoryDto.setName("Electronics");

        productDto.setCategory(categoryDto);

        assertNotNull(productDto.getCategory());
        assertEquals(1L, productDto.getCategory().getId());
        assertEquals("Electronics", productDto.getCategory().getName());
    }

    @Test
    void productDto_AllFieldsNull() {
        ProductDto productDto = new ProductDto();

        productDto.setId(null);
        productDto.setName(null);
        productDto.setDescription(null);
        productDto.setImageUrl(null);
        productDto.setPrice(null);
        productDto.setCategory(null);

        assertNull(productDto.getId());
        assertNull(productDto.getName());
        assertNull(productDto.getDescription());
        assertNull(productDto.getImageUrl());
        assertNull(productDto.getPrice());
        assertNull(productDto.getCategory());
    }

    @Test
    void productDto_AllFieldsTogether() {
        ProductDto productDto = new ProductDto();
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(1L);
        categoryDto.setName("Electronics");

        productDto.setId(1L);
        productDto.setName("Laptop");
        productDto.setDescription("High-end laptop");
        productDto.setImageUrl("https://example.com/laptop.jpg");
        productDto.setPrice(1299.99);
        productDto.setCategory(categoryDto);

        assertEquals(1L, productDto.getId());
        assertEquals("Laptop", productDto.getName());
        assertEquals("High-end laptop", productDto.getDescription());
        assertEquals("https://example.com/laptop.jpg", productDto.getImageUrl());
        assertEquals(1299.99, productDto.getPrice());
        assertNotNull(productDto.getCategory());
    }

    // ==================== CategoryDto Tests ====================

    @Test
    void categoryDto_IdGetterAndSetter() {
        CategoryDto categoryDto = new CategoryDto();
        Long id = 1L;

        categoryDto.setId(id);

        assertEquals(id, categoryDto.getId());
    }

    @Test
    void categoryDto_NameGetterAndSetter() {
        CategoryDto categoryDto = new CategoryDto();
        String name = "Electronics";

        categoryDto.setName(name);

        assertEquals(name, categoryDto.getName());
    }

    @Test
    void categoryDto_DescriptionGetterAndSetter() {
        CategoryDto categoryDto = new CategoryDto();
        String description = "Electronic devices and accessories";

        categoryDto.setDescription(description);

        assertEquals(description, categoryDto.getDescription());
    }

    @Test
    void categoryDto_AllFieldsNull() {
        CategoryDto categoryDto = new CategoryDto();

        categoryDto.setId(null);
        categoryDto.setName(null);
        categoryDto.setDescription(null);

        assertNull(categoryDto.getId());
        assertNull(categoryDto.getName());
        assertNull(categoryDto.getDescription());
    }

    @Test
    void categoryDto_AllFieldsTogether() {
        CategoryDto categoryDto = new CategoryDto();

        categoryDto.setId(1L);
        categoryDto.setName("Electronics");
        categoryDto.setDescription("Electronic devices");

        assertEquals(1L, categoryDto.getId());
        assertEquals("Electronics", categoryDto.getName());
        assertEquals("Electronic devices", categoryDto.getDescription());
    }

    // ==================== SearchRequestDto Tests ====================

    @Test
    void searchRequestDto_QueryGetterAndSetter() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        String query = "laptop";

        searchRequestDto.setQuery(query);

        assertEquals(query, searchRequestDto.getQuery());
    }

    @Test
    void searchRequestDto_PageSizeGetterAndSetter() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        Integer pageSize = 10;

        searchRequestDto.setPageSize(pageSize);

        assertEquals(pageSize, searchRequestDto.getPageSize());
    }

    @Test
    void searchRequestDto_PageNumberGetterAndSetter() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();
        Integer pageNumber = 0;

        searchRequestDto.setPageNumber(pageNumber);

        assertEquals(pageNumber, searchRequestDto.getPageNumber());
    }

    @Test
    void searchRequestDto_SortParamListGetterAndSetter() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();

        SortParam sortParam = new SortParam();
        sortParam.setParamName("price");
        sortParam.setSortOrder(SortOrder.ASC);

        List<SortParam> sortParamList = new ArrayList<>();
        sortParamList.add(sortParam);

        searchRequestDto.setSortParamList(sortParamList);

        assertNotNull(searchRequestDto.getSortParamList());
        assertEquals(1, searchRequestDto.getSortParamList().size());
        assertEquals("price", searchRequestDto.getSortParamList().get(0).getParamName());
    }

    @Test
    void searchRequestDto_DefaultSortParamListIsEmpty() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();

        assertNotNull(searchRequestDto.getSortParamList());
        assertTrue(searchRequestDto.getSortParamList().isEmpty());
    }

    @Test
    void searchRequestDto_AllFieldsNull() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();

        searchRequestDto.setQuery(null);
        searchRequestDto.setPageSize(null);
        searchRequestDto.setPageNumber(null);
        searchRequestDto.setSortParamList(null);

        assertNull(searchRequestDto.getQuery());
        assertNull(searchRequestDto.getPageSize());
        assertNull(searchRequestDto.getPageNumber());
        assertNull(searchRequestDto.getSortParamList());
    }

    @Test
    void searchRequestDto_AllFieldsTogether() {
        SearchRequestDto searchRequestDto = new SearchRequestDto();

        SortParam sortParam = new SortParam();
        sortParam.setParamName("name");
        sortParam.setSortOrder(SortOrder.DESC);

        List<SortParam> sortParamList = new ArrayList<>();
        sortParamList.add(sortParam);

        searchRequestDto.setQuery("phone");
        searchRequestDto.setPageSize(20);
        searchRequestDto.setPageNumber(2);
        searchRequestDto.setSortParamList(sortParamList);

        assertEquals("phone", searchRequestDto.getQuery());
        assertEquals(20, searchRequestDto.getPageSize());
        assertEquals(2, searchRequestDto.getPageNumber());
        assertEquals(1, searchRequestDto.getSortParamList().size());
    }

    // ==================== SortParam Tests ====================

    @Test
    void sortParam_ParamNameGetterAndSetter() {
        SortParam sortParam = new SortParam();
        String paramName = "price";

        sortParam.setParamName(paramName);

        assertEquals(paramName, sortParam.getParamName());
    }

    @Test
    void sortParam_SortOrderGetterAndSetter_Asc() {
        SortParam sortParam = new SortParam();

        sortParam.setSortOrder(SortOrder.ASC);

        assertEquals(SortOrder.ASC, sortParam.getSortOrder());
    }

    @Test
    void sortParam_SortOrderGetterAndSetter_Desc() {
        SortParam sortParam = new SortParam();

        sortParam.setSortOrder(SortOrder.DESC);

        assertEquals(SortOrder.DESC, sortParam.getSortOrder());
    }

    @Test
    void sortParam_AllFieldsNull() {
        SortParam sortParam = new SortParam();

        sortParam.setParamName(null);
        sortParam.setSortOrder(null);

        assertNull(sortParam.getParamName());
        assertNull(sortParam.getSortOrder());
    }

    @Test
    void sortParam_AllFieldsTogether() {
        SortParam sortParam = new SortParam();

        sortParam.setParamName("createdAt");
        sortParam.setSortOrder(SortOrder.DESC);

        assertEquals("createdAt", sortParam.getParamName());
        assertEquals(SortOrder.DESC, sortParam.getSortOrder());
    }

    // ==================== UserDto Tests ====================

    @Test
    void userDto_IdGetterAndSetter() {
        UserDto userDto = new UserDto();
        Long id = 1L;

        userDto.setId(id);

        assertEquals(id, userDto.getId());
    }

    @Test
    void userDto_NameGetterAndSetter() {
        UserDto userDto = new UserDto();
        String name = "John Doe";

        userDto.setName(name);

        assertEquals(name, userDto.getName());
    }

    @Test
    void userDto_EmailGetterAndSetter() {
        UserDto userDto = new UserDto();
        String email = "john.doe@example.com";

        userDto.setEmail(email);

        assertEquals(email, userDto.getEmail());
    }

    @Test
    void userDto_AllFieldsNull() {
        UserDto userDto = new UserDto();

        userDto.setId(null);
        userDto.setName(null);
        userDto.setEmail(null);

        assertNull(userDto.getId());
        assertNull(userDto.getName());
        assertNull(userDto.getEmail());
    }

    @Test
    void userDto_AllFieldsTogether() {
        UserDto userDto = new UserDto();

        userDto.setId(100L);
        userDto.setName("Jane Doe");
        userDto.setEmail("jane.doe@example.com");

        assertEquals(100L, userDto.getId());
        assertEquals("Jane Doe", userDto.getName());
        assertEquals("jane.doe@example.com", userDto.getEmail());
    }

    @Test
    void userDto_EmptyStringValues() {
        UserDto userDto = new UserDto();

        userDto.setName("");
        userDto.setEmail("");

        assertEquals("", userDto.getName());
        assertEquals("", userDto.getEmail());
    }

    // ==================== SortOrder Enum Tests ====================

    @Test
    void sortOrder_AscValue() {
        SortOrder sortOrder = SortOrder.ASC;

        assertEquals(SortOrder.ASC, sortOrder);
        assertEquals("ASC", sortOrder.name());
    }

    @Test
    void sortOrder_DescValue() {
        SortOrder sortOrder = SortOrder.DESC;

        assertEquals(SortOrder.DESC, sortOrder);
        assertEquals("DESC", sortOrder.name());
    }

    @Test
    void sortOrder_Values() {
        SortOrder[] values = SortOrder.values();

        assertEquals(2, values.length);
        assertEquals(SortOrder.ASC, values[0]);
        assertEquals(SortOrder.DESC, values[1]);
    }

    @Test
    void sortOrder_ValueOf() {
        assertEquals(SortOrder.ASC, SortOrder.valueOf("ASC"));
        assertEquals(SortOrder.DESC, SortOrder.valueOf("DESC"));
    }

    @Test
    void sortOrder_ValueOf_InvalidThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> SortOrder.valueOf("INVALID"));
    }

    @Test
    void sortOrder_Ordinal() {
        assertEquals(0, SortOrder.ASC.ordinal());
        assertEquals(1, SortOrder.DESC.ordinal());
    }
}
