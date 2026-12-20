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

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final InventoryService inventoryService;

    public ProductController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("{id}/reservations")
    public ProductResponse reserve(@PathVariable Long id, @RequestBody @Valid ReserveRequest request){
        
        return  inventoryService.reserveStock(id, request.quantity());
    }


}
