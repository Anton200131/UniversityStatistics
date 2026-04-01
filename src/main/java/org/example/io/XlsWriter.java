package org.example.io;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.model.Statistics;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class XlsWriter {

    private XlsWriter() {}

    public static void writeStatistics(List<Statistics> statisticsList, String filePath) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Статистика");

        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFont(headerFont);

        Row headerRow = sheet.createRow(0);
        String[] headers = {"Профиль", "Средний балл", "Кол-во студентов", "Кол-во вузов", "Вузы"};

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Statistics stats : statisticsList) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(stats.getProfile().getProfileName());
            row.createCell(1).setCellValue(stats.getAvgExamScore());
            row.createCell(2).setCellValue(stats.getNumberOfStudents());
            row.createCell(3).setCellValue(stats.getNumberOfUniversities());
            row.createCell(4).setCellValue(stats.getUniversityNames());
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        }
        workbook.close();
    }
}
