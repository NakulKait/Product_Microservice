package com.techie.microservice.product.service;

import com.techie.microservice.product.dto.ProductRequestDto;
import com.techie.microservice.product.dto.ProductResponseDto;
import com.techie.microservice.product.model.Product;
import com.techie.microservice.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;


    @Test
    void createProduct_shouldCreateAndSaveProduct() {

        // Arrange
        ProductRequestDto requestDto = new ProductRequestDto();

        requestDto.setId(1);
        requestDto.setName("Laptop");
        requestDto.setDescription("Gaming Laptop");
        requestDto.setPrice(new BigDecimal("75000"));

        Product savedProduct = new Product();

        savedProduct.setId(1);
        savedProduct.setName("Laptop");
        savedProduct.setDescription("Gaming Laptop");
        savedProduct.setPrice(new BigDecimal("75000"));

        when(productRepository.save(any(Product.class)))
                .thenReturn(savedProduct);


        // Act
        Product result = productService.createProduct(requestDto);


        // Assert
        assertNotNull(result);

        assertEquals(1, result.getId());
        assertEquals("Laptop", result.getName());
        assertEquals("Gaming Laptop", result.getDescription());
        assertEquals(new BigDecimal("75000"), result.getPrice());


        // Verify repository save was called once
        verify(productRepository, times(1))
                .save(any(Product.class));
    }


    @Test
    void getProduct_shouldReturnProductResponseDtoList() {

        // Arrange
        Product product1 = new Product();

        product1.setId(1);
        product1.setName("Laptop");
        product1.setDescription("Gaming Laptop");
        product1.setPrice(new BigDecimal("75000"));


        Product product2 = new Product();

        product2.setId(2);
        product2.setName("Mobile");
        product2.setDescription("Smart Phone");
        product2.setPrice(new BigDecimal("30000"));


        List<Product> products = new ArrayList<>();

        products.add(product1);
        products.add(product2);


        when(productRepository.findAll())
                .thenReturn(products);


        // Act
        List<ProductResponseDto> result =
                productService.getProduct();


        // Assert
        assertNotNull(result);

        assertEquals(2, result.size());


        // Verify first DTO
        assertEquals(1, result.get(0).getId());
        assertEquals("Laptop", result.get(0).getName());
        assertEquals(
                "Gaming Laptop",
                result.get(0).getDescription()
        );
        assertEquals(
                new BigDecimal("75000"),
                result.get(0).getPrice()
        );


        // Verify second DTO
        assertEquals(2, result.get(1).getId());
        assertEquals("Mobile", result.get(1).getName());
        assertEquals(
                "Smart Phone",
                result.get(1).getDescription()
        );
        assertEquals(
                new BigDecimal("30000"),
                result.get(1).getPrice()
        );


        // Verify repository was called once
        verify(productRepository, times(1))
                .findAll();
    }


    @Test
    void getProduct_shouldReturnEmptyList_whenNoProductsExist() {

        // Arrange
        when(productRepository.findAll())
                .thenReturn(new ArrayList<>());


        // Act
        List<ProductResponseDto> result =
                productService.getProduct();


        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());


        // Verify repository was called once
        verify(productRepository, times(1))
                .findAll();
    }
}
