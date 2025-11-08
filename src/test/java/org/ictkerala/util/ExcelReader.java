package org.ictkerala.util;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class ExcelReader {
		    private String excelPath;

	    public ExcelReader(String path) {
        this.excelPath = "E:\\SDET_2025\\Maven_OrangeHrm\\src\\test\\resources\\credentials";
    }

    public String[] readCredentials() {
	        // returns [username, password] from first data row
        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row header = sheet.getRow(0);
            Row data = sheet.getRow(1);

            String username = data.getCell(0).getStringCellValue();
            String password = data.getCell(1).getStringCellValue();

            return new String[] { username, password };
        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file", e);
        }
    }	}
