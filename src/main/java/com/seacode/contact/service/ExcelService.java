package com.seacode.contact.service;

import com.seacode.contact.entity.Contact;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.*;

@Service
public class ExcelService {

    @Value("${app.excel.path}")
    private String excelPath;

    public synchronized void appendContact(Contact c) {
        try {
            File file = new File(excelPath);
            file.getParentFile().mkdirs();

            Workbook workbook;
            Sheet sheet;

            if (file.exists()) {
                workbook = WorkbookFactory.create(new FileInputStream(file));
                sheet = workbook.getSheetAt(0);
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Contacts");
                Row header = sheet.createRow(0);
                String[] cols = {"ID", "Name", "Email", "Phone", "Subject", "Message", "Created At"};
                for (int i = 0; i < cols.length; i++) {
                    Cell cell = header.createCell(i);
                    cell.setCellValue(cols[i]);
                    CellStyle style = workbook.createCellStyle();
                    Font font = workbook.createFont();
                    font.setBold(true);
                    style.setFont(font);
                    cell.setCellStyle(style);
                }
            }

            int lastRow = sheet.getLastRowNum();
            Row row = sheet.createRow(lastRow + 1);
            row.createCell(0).setCellValue(c.getId() != null ? c.getId() : 0);
            row.createCell(1).setCellValue(c.getName());
            row.createCell(2).setCellValue(c.getEmail());
            row.createCell(3).setCellValue(c.getPhone());
            row.createCell(4).setCellValue(c.getSubject() != null ? c.getSubject() : "");
            row.createCell(5).setCellValue(c.getMessage());
            row.createCell(6).setCellValue(c.getCreatedAt().toString());

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }
            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}