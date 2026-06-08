package com.orderflow.workflow.service;

import com.orderflow.workflow.model.OrderContext;
import com.orderflow.workflow.model.OrderReportRow;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WorkflowReportGenerator {

    public void generate(
            Map<String, OrderContext> orders,
            Path outputFile)
            throws Exception {

        try (XSSFWorkbook workbook =
                     new XSSFWorkbook()) {

            List<OrderReportRow> rows =
                    buildRows(orders);

            createSummarySheet(
                    workbook,
                    rows);

            createInProgressSheet(
                    workbook,
                    rows);

            createTerminalSheet(
                    workbook,
                    rows,
                    "COMPLETED");

            createTerminalSheet(
                    workbook,
                    rows,
                    "FAILED");

            createTerminalSheet(
                    workbook,
                    rows,
                    "CANCELLED");

            try (FileOutputStream out =
                         new FileOutputStream(
                                 outputFile.toFile())) {

                workbook.write(out);
            }
        }
    }

    private List<OrderReportRow> buildRows(
            Map<String, OrderContext> orders) {

        return orders.values()
                .stream()
                .map(context -> {

                    long durationMinutes =
                            Duration.between(
                                            context.getFirstEventTime(),
                                            context.getLastEventTime())
                                    .toMinutes();

                    return new OrderReportRow(
                            context.getOrderId(),
                            context.getCurrentState(),
                            durationMinutes,
                            context.getEventCount());
                })
                .collect(Collectors.toList());
    }

    private void createSummarySheet(
            XSSFWorkbook workbook,
            List<OrderReportRow> rows) {

        Sheet sheet =
                workbook.createSheet("Summary");

        createHeader(sheet);

        List<OrderReportRow> top5 =
                rows.stream()
                        .sorted(
                                Comparator.comparingLong(
                                                OrderReportRow::getDurationMinutes)
                                        .reversed())
                        .limit(5)
                        .toList();

        int rowNum = 1;

        for (OrderReportRow row : top5) {

            writeRow(
                    sheet,
                    rowNum++,
                    row);
        }

        autoSize(sheet);
    }

    private void createInProgressSheet(
            XSSFWorkbook workbook,
            List<OrderReportRow> rows) {

        Sheet sheet =
                workbook.createSheet("InProgress");

        createHeader(sheet);

        int rowNum = 1;

        for (OrderReportRow row : rows) {

            if (!isTerminal(
                    row.getState())) {

                writeRow(
                        sheet,
                        rowNum++,
                        row);
            }
        }

        autoSize(sheet);
    }

    private void createTerminalSheet(
            XSSFWorkbook workbook,
            List<OrderReportRow> rows,
            String state) {

        Sheet sheet =
                workbook.createSheet(state);

        createHeader(sheet);

        int rowNum = 1;

        for (OrderReportRow row : rows) {

            if (state.equals(
                    row.getState())) {

                writeRow(
                        sheet,
                        rowNum++,
                        row);
            }
        }

        autoSize(sheet);
    }

    private void createHeader(
            Sheet sheet) {

        Row header =
                sheet.createRow(0);

        header.createCell(0)
                .setCellValue(
                        "order_id");

        header.createCell(1)
                .setCellValue(
                        "state");

        header.createCell(2)
                .setCellValue(
                        "duration_minutes");

        header.createCell(3)
                .setCellValue(
                        "event_count");
    }

    private void writeRow(
            Sheet sheet,
            int rowNum,
            OrderReportRow row) {

        Row excelRow =
                sheet.createRow(rowNum);

        excelRow.createCell(0)
                .setCellValue(
                        row.getOrderId());

        excelRow.createCell(1)
                .setCellValue(
                        row.getState());

        excelRow.createCell(2)
                .setCellValue(
                        row.getDurationMinutes());

        excelRow.createCell(3)
                .setCellValue(
                        row.getEventCount());
    }

    private boolean isTerminal(
            String state) {

        return state.equals("COMPLETED")
                || state.equals("FAILED")
                || state.equals("CANCELLED");
    }

    private void autoSize(
            Sheet sheet) {

        for (int i = 0; i < 4; i++) {

            sheet.autoSizeColumn(i);
        }
    }
}