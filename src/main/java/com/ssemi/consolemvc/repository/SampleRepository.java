package com.ssemi.consolemvc.repository;

import com.ssemi.consolemvc.model.Sample;

import java.util.List;

public interface SampleRepository {
    void save(Sample sample);

    List<Sample> findAll();
}
