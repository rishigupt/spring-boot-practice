package com.rishi.spring_boot_demo.service;

import com.rishi.spring_boot_demo.domain.Product;
import com.rishi.spring_boot_demo.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import com.rishi.spring_boot_demo.dto.ProductResponse;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse reserveStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        product.reserve(quantity);
        return new ProductResponse(product.getId(), product.getName(), product.getStock());
    }

    @Transactional
    public ProductResponse createProduct(String name, int stock) {
        Product saved = productRepository.save(new Product (name, stock));
        return new ProductResponse(saved.getId(), saved.getName(), saved.getStock());
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll()
        .stream()
        .map(this::toResponse)
        .toList();
    }


    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
                return toResponse(product);    
    }


    private ProductResponse toResponse(Product product){
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getStock()
        );
        
    }

    


}
