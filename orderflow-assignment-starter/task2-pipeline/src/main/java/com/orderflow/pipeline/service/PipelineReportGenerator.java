package com.orderflow.pipeline.service;

import com.orderflow.pipeline.model.RequestRecord;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.nio.file.Path;
import java.util.List;

public class PipelineReportGenerator {

    public void generate(
            List<RequestRecord> requests,
            Path file)
            throws Exception {

        Workbook wb =
                new XSSFWorkbook();

        for (String action :
                List.of(
                        "CREATE_ORDER",
                        "CANCEL_ORDER",
                        "UPDATE_ADDRESS")) {

            Sheet sheet =
                    wb.createSheet(action);

            Row header =
                    sheet.createRow(0);

            header.createCell(0)
                    .setCellValue("action");

            header.createCell(1)
                    .setCellValue("accepted");

            header.createCell(2)
                    .setCellValue("rejected");

            long accepted =
                    requests.stream()
                            .filter(r ->
                                    action.equals(
                                            r.getAction()))
                            .filter(r ->
                                    "VALIDATED".equals(
                                            r.getStage()))
                            .count();

            long rejected =
                    requests.stream()
                            .filter(r ->
                                    action.equals(
                                            r.getAction()))
                            .filter(r ->
                                    "REJECTED".equals(
                                            r.getStage()))
                            .count();

            Row row =
                    sheet.createRow(1);

            row.createCell(0)
                    .setCellValue(action);

            row.createCell(1)
                    .setCellValue(accepted);

            row.createCell(2)
                    .setCellValue(rejected);
        }

        try (FileOutputStream out =
                     new FileOutputStream(
                             file.toFile())) {

            wb.write(out);
        }

        wb.close();
    }
}