package com.ssemi.consolemvc.view;

import com.ssemi.consolemvc.model.Sample;

import java.util.List;
import java.util.Scanner;

public class ConsoleSampleView implements SampleView {
    private final Scanner scanner;

    public ConsoleSampleView(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public int readMenu() {
        System.out.println();
        System.out.println("=== Console MVC Sample Menu ===");
        System.out.println("1. Register sample");
        System.out.println("2. List samples");
        System.out.println("0. Exit");
        System.out.print("Select: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    @Override
    public SampleInput readSampleInput() {
        System.out.print("Sample ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Average production time minutes: ");
        int averageProductionTimeMinutes = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Yield rate: ");
        double yieldRate = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Stock quantity: ");
        int stockQuantity = Integer.parseInt(scanner.nextLine().trim());
        return new SampleInput(id, name, averageProductionTimeMinutes, yieldRate, stockQuantity);
    }

    @Override
    public void showSamples(List<Sample> samples) {
        if (samples.isEmpty()) {
            System.out.println("No samples registered.");
            return;
        }

        System.out.printf("%-14s %-24s %8s %8s %8s%n", "ID", "Name", "Minutes", "Yield", "Stock");
        for (Sample sample : samples) {
            System.out.printf(
                    "%-14s %-24s %8d %8.2f %8d%n",
                    sample.id(),
                    sample.name(),
                    sample.averageProductionTimeMinutes(),
                    sample.yieldRate(),
                    sample.stockQuantity()
            );
        }
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showError(String message) {
        System.out.println("ERROR: " + message);
    }
}
