package com.techie.microservice.product.service;


import com.techie.microservice.product.controller.ProductController;
import com.techie.microservice.product.dto.ProductRequestDto;
import com.techie.microservice.product.dto.ProductResponseDto;
import com.techie.microservice.product.model.Product;
import com.techie.microservice.product.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@Slf4j
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;
    private final Logger logger =
            LoggerFactory.getLogger(ProductController.class);

    public ProductServiceImpl(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(ProductRequestDto productRequestDto) {
        Product product = new Product();
        product.setId(productRequestDto.getId());
        product.setDescription(productRequestDto.getDescription());
        product.setName(productRequestDto.getName());
        product.setPrice(productRequestDto.getPrice());

        productRepository.save(product);
        logger.info("Product created successfully : {} " , productRequestDto);

        return product;
    }

    @Override
    public List<ProductResponseDto> getProduct() {

            List<Product> products = productRepository.findAll();

            List<ProductResponseDto> productResponseDtos = new ArrayList<>();

            for (Product product : products) {

                ProductResponseDto dto = new ProductResponseDto();

                dto.setId(product.getId());
                dto.setName(product.getName());
                dto.setDescription(product.getDescription());
                dto.setPrice(product.getPrice());

                productResponseDtos.add(dto);
            }

            return productResponseDtos;
        }
    }

