package com.techie.microservice.product.service;

import com.techie.microservice.product.dto.ProductRequestDto;
import com.techie.microservice.product.dto.ProductResponseDto;
import com.techie.microservice.product.model.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(ProductRequestDto productRequestDto);
    List<ProductResponseDto> getProduct();
}
