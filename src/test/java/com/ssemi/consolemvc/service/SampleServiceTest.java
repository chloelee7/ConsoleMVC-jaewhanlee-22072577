package com.ssemi.consolemvc.service;

import com.ssemi.consolemvc.model.Sample;
import com.ssemi.consolemvc.repository.InMemorySampleRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SampleServiceTest {
    @Test
    void registersAndListsSamples() {
        SampleService service = new SampleService(new InMemorySampleRepository());

        service.registerSample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5);

        List<Sample> samples = service.listSamples();
        assertEquals(1, samples.size());
        assertEquals(new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5), samples.get(0));
    }
}
