package com.techie.microservice.product.controller;

import com.techie.microservice.product.dto.ProductRequestDto;
import com.techie.microservice.product.dto.ProductResponseDto;
import com.techie.microservice.product.model.Product;
import com.techie.microservice.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    private final Logger logger =
            LoggerFactory.getLogger(ProductController.class);


//    public ProductController(ProductService productService) {
//        this.productService = productService;
//    }

    @PostMapping("/createProduct")
    @ResponseStatus(HttpStatus.CREATED)

    public Product createProduct(@RequestBody ProductRequestDto productRequestDto){
        try{
            logger.info("Creating product: {}", productRequestDto);
            return productService.createProduct(productRequestDto);
        } catch (Exception e) {
            logger.error("Failed to create product", e);
            throw e;
        }
    }

    @GetMapping("/getProduct")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponseDto> getProducts(){
        return productService.getProduct();
    }
}
