package com.rishi.spring_boot_demo.dto;

import jakarta.validation.constraints.Positive;

public record ReserveRequest(@Positive int quantity) {}
