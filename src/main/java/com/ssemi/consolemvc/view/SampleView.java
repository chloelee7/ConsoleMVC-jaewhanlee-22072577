package com.ssemi.consolemvc.view;

import com.ssemi.consolemvc.model.Sample;

import java.util.List;

public interface SampleView {
    int readMenu();

    SampleInput readSampleInput();

    void showSamples(List<Sample> samples);

    void showMessage(String message);

    void showError(String message);
}
