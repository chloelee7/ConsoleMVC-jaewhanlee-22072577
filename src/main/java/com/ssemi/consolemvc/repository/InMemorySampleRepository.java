package com.ssemi.consolemvc.repository;

import com.ssemi.consolemvc.model.Sample;

import java.util.ArrayList;
import java.util.List;

public class InMemorySampleRepository implements SampleRepository {
    private final List<Sample> samples = new ArrayList<>();

    @Override
    public void save(Sample sample) {
        samples.add(sample);
    }

    @Override
    public List<Sample> findAll() {
        return List.copyOf(samples);
    }
}
