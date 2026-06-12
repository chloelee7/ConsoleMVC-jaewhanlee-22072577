package com.ssemi.consolemvc.model;

public record Sample(
        String id,
        String name,
        int averageProductionTimeMinutes,
        double yieldRate,
        int stockQuantity
) {
}
