package com.ssemi.consolemvc.service;

import com.ssemi.consolemvc.model.Sample;
import com.ssemi.consolemvc.repository.SampleRepository;

import java.util.List;

public class SampleService {
    private final SampleRepository sampleRepository;

    public SampleService(SampleRepository sampleRepository) {
        this.sampleRepository = sampleRepository;
    }

    public void registerSample(
            String id,
            String name,
            int averageProductionTimeMinutes,
            double yieldRate,
            int stockQuantity
    ) {
        sampleRepository.save(new Sample(id, name, averageProductionTimeMinutes, yieldRate, stockQuantity));
    }

    public List<Sample> listSamples() {
        return sampleRepository.findAll();
    }
}
