package com.techie.microservice.product.controller;

import com.techie.microservice.product.dto.ProductRequestDto;
import com.techie.microservice.product.dto.ProductResponseDto;
import com.techie.microservice.product.model.Product;
import com.techie.microservice.product.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;


    @Test
    void createProduct_shouldReturnCreatedProduct() {

        // Arrange
        ProductRequestDto requestDto = new ProductRequestDto();

        Product product = new Product();
        product.setId(1);
        product.setName("Laptop");
        product.setDescription("Gaming Laptop");
        product.setPrice(new BigDecimal("75000"));

        when(productService.createProduct(requestDto))
                .thenReturn(product);

        // Act
        Product result = productController.createProduct(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals("Gaming Laptop", result.getDescription());
        assertEquals(new BigDecimal("75000"), result.getPrice());

        verify(productService, times(1))
                .createProduct(requestDto);
    }


    @Test
    void createProduct_shouldThrowException_whenServiceFails() {

        // Arrange
        ProductRequestDto requestDto = new ProductRequestDto();

        RuntimeException exception =
                new RuntimeException("Database error");

        when(productService.createProduct(requestDto))
                .thenThrow(exception);

        // Act & Assert
        RuntimeException thrownException = assertThrows(
                RuntimeException.class,
                () -> productController.createProduct(requestDto)
        );

        assertEquals("Database error", thrownException.getMessage());

        verify(productService, times(1))
                .createProduct(requestDto);
    }


    @Test
    void getProducts_shouldReturnProductList() {

        // Arrange
        ProductResponseDto product1 = new ProductResponseDto();
        product1.setId(1);
        product1.setName("Laptop");
        product1.setDescription("Gaming Laptop");
        product1.setPrice(new BigDecimal("75000"));

        ProductResponseDto product2 = new ProductResponseDto();
        product2.setId(2);
        product2.setName("Mobile");
        product2.setDescription("Smart Phone");
        product2.setPrice(new BigDecimal("30000"));

        List<ProductResponseDto> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);

        when(productService.getProduct())
                .thenReturn(products);

        // Act
        List<ProductResponseDto> result =
                productController.getProducts();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals("Laptop", result.get(0).getName());
        assertEquals("Mobile", result.get(1).getName());

        verify(productService, times(1))
                .getProduct();
    }
}
