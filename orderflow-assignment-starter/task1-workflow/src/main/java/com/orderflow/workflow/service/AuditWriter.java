package com.orderflow.workflow.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orderflow.workflow.model.AuditRecord;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AuditWriter {

    private final BufferedWriter writer;

    private final ObjectMapper mapper =
            new ObjectMapper();

    public AuditWriter(Path file)
            throws IOException {

        writer = Files.newBufferedWriter(file);
    }

    public void write(AuditRecord record)
            throws IOException {

        writer.write(
                mapper.writeValueAsString(record));

        writer.newLine();
    }

    public void close() throws IOException {

        writer.close();
    }
}