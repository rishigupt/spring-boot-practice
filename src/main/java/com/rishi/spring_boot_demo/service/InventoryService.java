package com.rishi.spring_boot_demo.service;

import com.rishi.spring_boot_demo.domain.Product;
import com.rishi.spring_boot_demo.repository.ProductRepository;

import jakarta.transaction.Transactional;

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
        return new ProductResponse(product.getId, product.getName(), product.getStock());
    }
    


}
