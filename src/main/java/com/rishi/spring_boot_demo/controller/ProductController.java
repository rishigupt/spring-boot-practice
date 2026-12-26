package com.rishi.spring_boot_demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.rishi.spring_boot_demo.dto.ReserveRequest;
import com.rishi.spring_boot_demo.service.InventoryService;
import com.rishi.spring_boot_demo.dto.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.rishi.spring_boot_demo.dto.CreateProductRequest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("{id}/reservations")
    public ProductResponse reserve(@PathVariable Long id, @RequestBody @Valid ReserveRequest reserveRequest){
        return  inventoryService.reserveStock(id, reserveRequest.quantity());
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create (@RequestBody @Valid CreateProductRequest productRequest){
        ProductResponse created = inventoryService.createProduct(productRequest.name(), productRequest.stock());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return inventoryService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return inventoryService.getProductById(id);
    }
    
}
