package com.ssemi.consolemvc.controller;

import com.ssemi.consolemvc.service.SampleService;
import com.ssemi.consolemvc.view.SampleInput;
import com.ssemi.consolemvc.view.SampleView;

public class SampleController {
    private final SampleService sampleService;
    private final SampleView sampleView;

    public SampleController(SampleService sampleService, SampleView sampleView) {
        this.sampleService = sampleService;
        this.sampleView = sampleView;
    }

    public void run() {
        boolean running = true;
        while (running) {
            try {
                int menu = sampleView.readMenu();
                switch (menu) {
                    case 1 -> registerSample();
                    case 2 -> sampleView.showSamples(sampleService.listSamples());
                    case 0 -> running = false;
                    default -> sampleView.showError("Unknown menu: " + menu);
                }
            } catch (NumberFormatException exception) {
                sampleView.showError("Numeric input is required.");
            }
        }
    }

    private void registerSample() {
        SampleInput input = sampleView.readSampleInput();
        sampleService.registerSample(
                input.id(),
                input.name(),
                input.averageProductionTimeMinutes(),
                input.yieldRate(),
                input.stockQuantity()
        );
        sampleView.showMessage("Sample registered: " + input.id());
    }
}
