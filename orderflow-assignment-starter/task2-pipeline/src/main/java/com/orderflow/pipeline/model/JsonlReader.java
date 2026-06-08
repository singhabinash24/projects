package com.orderflow.pipeline.model;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class JsonlReader {

    private final ObjectMapper mapper =
            new ObjectMapper();

    public List<RequestRecord> read(
            Path input,
            Path parseErrorLog)
            throws Exception {

        List<RequestRecord> result =
                new ArrayList<>();

        List<String> lines =
                Files.readAllLines(input);

        List<String> errors =
                new ArrayList<>();

        int lineNo = 1;

        for (String line : lines) {

            try {

                result.add(
                        mapper.readValue(
                                line,
                                RequestRecord.class));

            } catch (Exception ex) {

                errors.add(
                        "Line "
                                + lineNo
                                + " : "
                                + ex.getMessage());
            }

            lineNo++;
        }

        Files.write(
                parseErrorLog,
                errors);

        return result;
    }
}