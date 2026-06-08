package com.orderflow.workflow.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class AnomalyWriter {

    public void write(
            List<String> anomalies,
            Path file)
            throws Exception {

        Files.write(
                file,
                anomalies);
    }
}