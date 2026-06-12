package com.ssemi.consolemvc.controller;

import com.ssemi.consolemvc.model.Sample;
import com.ssemi.consolemvc.repository.InMemorySampleRepository;
import com.ssemi.consolemvc.service.SampleService;
import com.ssemi.consolemvc.view.SampleInput;
import com.ssemi.consolemvc.view.SampleView;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SampleControllerTest {
    @Test
    void runsRegisterAndListFlowThroughView() {
        FakeSampleView view = new FakeSampleView(
                List.of(1, 2, 0),
                List.of(new SampleInput("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5))
        );
        SampleService service = new SampleService(new InMemorySampleRepository());
        SampleController controller = new SampleController(service, view);

        controller.run();

        assertTrue(view.messages.contains("Sample registered: SAMPLE-001"));
        assertEquals(List.of(new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5)), view.displayedSamples);
    }

    @Test
    void showsErrorAndContinuesAfterUnknownMenu() {
        FakeSampleView view = new FakeSampleView(List.of(9, 0), List.of());
        SampleService service = new SampleService(new InMemorySampleRepository());
        SampleController controller = new SampleController(service, view);

        controller.run();

        assertTrue(view.messages.contains("ERROR: Unknown menu: 9"));
        assertEquals(0, view.showSamplesCount);
    }

    @Test
    void showsErrorAndContinuesAfterNonNumericMenuInput() {
        FakeSampleView view = new FakeSampleView(
                List.of(new NumberFormatException("not a number"), 0),
                List.of()
        );
        SampleService service = new SampleService(new InMemorySampleRepository());
        SampleController controller = new SampleController(service, view);

        controller.run();

        assertTrue(view.messages.contains("ERROR: Numeric input is required."));
    }

    @Test
    void listsEmptySamplesWhenNoSampleHasBeenRegistered() {
        FakeSampleView view = new FakeSampleView(List.of(2, 0), List.of());
        SampleService service = new SampleService(new InMemorySampleRepository());
        SampleController controller = new SampleController(service, view);

        controller.run();

        assertEquals(1, view.showSamplesCount);
        assertEquals(List.of(), view.displayedSamples);
    }

    private static class FakeSampleView implements SampleView {
        private final Queue<Object> menus;
        private final Queue<SampleInput> inputs;
        private final List<String> messages = new ArrayList<>();
        private List<Sample> displayedSamples = List.of();
        private int showSamplesCount;

        private FakeSampleView(List<?> menus, List<SampleInput> inputs) {
            this.menus = new ArrayDeque<>(menus);
            this.inputs = new ArrayDeque<>(inputs);
        }

        @Override
        public int readMenu() {
            Object menu = menus.remove();
            if (menu instanceof NumberFormatException exception) {
                throw exception;
            }
            return (Integer) menu;
        }

        @Override
        public SampleInput readSampleInput() {
            return inputs.remove();
        }

        @Override
        public void showSamples(List<Sample> samples) {
            showSamplesCount++;
            displayedSamples = List.copyOf(samples);
        }

        @Override
        public void showMessage(String message) {
            messages.add(message);
        }

        @Override
        public void showError(String message) {
            messages.add("ERROR: " + message);
        }
    }
}
