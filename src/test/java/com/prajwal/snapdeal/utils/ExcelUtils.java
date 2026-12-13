
package com.prajwal.snapdeal.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;

public class ExcelUtils {

    // Read test data from Excel
    public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {

        try (FileInputStream file = new FileInputStream(filePath);
             XSSFWorkbook workbook = new XSSFWorkbook(file)) {

            XSSFSheet sheet = workbook.getSheet(sheetName);

            // Verify sheet availability
            if (sheet == null) {

                throw new IllegalArgumentException("Sheet not found: " + sheetName);
            }

            // Verify header availability
            if (sheet.getRow(0) == null || sheet.getRow(0).getLastCellNum() <= 0) {

                throw new IllegalArgumentException("Excel headers must start at row 1");
            }

            int rows = sheet.getLastRowNum();

            int columns = sheet.getRow(0).getLastCellNum();

            List<Object[]> data = new ArrayList<>();

            DataFormatter formatter = new DataFormatter();

            int skippedRows = 0;

            // Read Excel data
            for (int i = 1; i <= rows; i++) {

                // Ignore missing rows
                if (sheet.getRow(i) == null) {

                    skippedRows++;

                    continue;
                }

                Object[] rowData = new Object[columns];

                boolean emptyRow = true;

                // Read individual cells
                for (int j = 0; j < columns; j++) {

                    String value = formatter.formatCellValue(sheet.getRow(i).getCell(j)).trim();

                    rowData[j] = value;

                    if (!value.isEmpty()) {

                        emptyRow = false;
                    }
                }

                // Ignore completely empty rows
                if (emptyRow) {

                    skippedRows++;

                    continue;
                }

                // Validate required cells
                for (int j = 0; j < columns; j++) {

                    if (rowData[j].toString().isEmpty()) {

                        throw new IllegalArgumentException("Missing data at Excel row " + (i + 1) + ", column " + (j + 1));
                    }
                }

                // Add valid data
                data.add(rowData);
            }

            if (data.isEmpty()) {

                throw new IllegalArgumentException("No test data found in sheet: " + sheetName);
            }

            System.out.println("Excel Sheet: " + sheetName);

            System.out.println("Total Valid Data Rows: " + data.size());

            System.out.println("Total Columns: " + columns);

            System.out.println("Empty Rows Ignored: " + skippedRows);

            return data.toArray(new Object[0][]);
        }
    }
}
