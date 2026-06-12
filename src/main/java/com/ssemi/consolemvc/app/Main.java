package com.ssemi.consolemvc.app;

import com.ssemi.consolemvc.controller.SampleController;
import com.ssemi.consolemvc.repository.InMemorySampleRepository;
import com.ssemi.consolemvc.service.SampleService;
import com.ssemi.consolemvc.view.ConsoleSampleView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InMemorySampleRepository repository = new InMemorySampleRepository();
        SampleService service = new SampleService(repository);
        ConsoleSampleView view = new ConsoleSampleView(new Scanner(System.in));
        new SampleController(service, view).run();
    }
}
