package com.ecomm_evomanex.microservices.product_services.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecomm_evomanex.microservices.product_services.dto.ProductRequest;
import com.ecomm_evomanex.microservices.product_services.dto.ProductResponse;
import com.ecomm_evomanex.microservices.product_services.model.Product;
import com.ecomm_evomanex.microservices.product_services.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .build();
        productRepository.save(product);
        log.info("Product created sucessfully");
        return new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice());
        }

         public List<ProductResponse> getAllProduct() {
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(), product.getDescription(), product.getPrice()))
                .toList();
         }


}
