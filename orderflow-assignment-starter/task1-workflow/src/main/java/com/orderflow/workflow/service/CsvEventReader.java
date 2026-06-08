package com.orderflow.workflow.service;

import com.orderflow.workflow.model.OrderEvent;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class CsvEventReader {

    public List<OrderEvent> read(String csvFile) throws Exception {

        List<OrderEvent> events = new ArrayList<>();

        try (
                FileReader reader = new FileReader(csvFile);
                CSVParser parser = CSVFormat.DEFAULT
                        .builder()
                        .setHeader()
                        .setSkipHeaderRecord(true)
                        .build()
                        .parse(reader)
        ) {

            long line = 2;

            for (CSVRecord record : parser) {

                OrderEvent event = new OrderEvent();

                event.setLineNumber(line++);
                event.setOrderId(record.get("order_id"));
                event.setTimestamp(
                        Instant.parse(record.get("timestamp")));
                event.setEventType(record.get("event_type"));
                event.setActor(record.get("actor"));
                event.setNote(record.get("note"));

                events.add(event);
            }
        }

        return events;
    }
}