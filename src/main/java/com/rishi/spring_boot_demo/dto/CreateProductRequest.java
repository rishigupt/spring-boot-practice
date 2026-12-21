package com.rishi.spring_boot_demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductRequest(
    @NotBlank(message = "Product name is required") String name,
    @PositiveOrZero(message = "Initial stock cannot be negative") int stock
) {}
