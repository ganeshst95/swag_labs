package com.qa.utils;

import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {

    public static Object[][] getData(String fileName, String sheetName) {
        DataFormatter formatter = new DataFormatter();

        try (InputStream is = new java.io.FileInputStream("src/test/resources/testdata/" + fileName);
        	     Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int rows = sheet.getLastRowNum();                 // data rows (header is row 0)
            int cols = sheet.getRow(0).getLastCellNum();      // number of columns

            Object[][] data = new Object[rows][cols];

            for (int r = 1; r <= rows; r++) {
                Row row = sheet.getRow(r);
                for (int c = 0; c < cols; c++) {
                    data[r - 1][c] = (row == null) ? "" : formatter.formatCellValue(row.getCell(c));
                }
            }
            return data;

        } catch (Exception e) {
            String path = new java.io.File("src/test/resources/testdata/" + fileName).getAbsolutePath();
            throw new RuntimeException("Could not read Excel: " + path + " / " + sheetName
                    + " | Cause: " + e, e);
        }
    }
}

