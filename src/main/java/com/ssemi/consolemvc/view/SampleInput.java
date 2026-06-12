package com.ssemi.consolemvc.view;

public record SampleInput(
        String id,
        String name,
        int averageProductionTimeMinutes,
        double yieldRate,
        int stockQuantity
) {
}
