package com.orderflow.workflow.service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class InvalidEventLogger {

    private final BufferedWriter writer;

    public InvalidEventLogger(Path path) throws IOException {

        this.writer = Files.newBufferedWriter(path);
    }

    public void log(
            long line,
            String orderId,
            String reason)
            throws IOException {

        writer.write(
                "Line="
                        + line
                        + ", Order="
                        + orderId
                        + ", Reason="
                        + reason);

        writer.newLine();
    }

    public void close() throws IOException {
        writer.close();
    }
}