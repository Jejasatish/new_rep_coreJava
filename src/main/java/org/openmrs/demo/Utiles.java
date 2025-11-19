package org.openmrs.demo;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utiles {
	
	public static Object[][] getTestDataFromExcel(String excelpath ,String sheetName) {
	    File excelFile = new File(excelpath);
	    XSSFWorkbook workbook = null;
	    try {
	        FileInputStream fisExcel = new FileInputStream(excelFile);
	        workbook = new XSSFWorkbook(fisExcel);
	    } catch (Throwable e) {
	        e.printStackTrace();
	    }

	    XSSFSheet sheet = workbook.getSheet(sheetName);

	    int rows = sheet.getLastRowNum();
	    int cols = sheet.getRow(0).getLastCellNum();

	    Object[][] data1 = new Object[rows][cols];

	    for (int i = 0; i < rows; i++) {
	        XSSFRow row = sheet.getRow(i + 1);
	        
	        for (int j = 0; j < cols; j++) {
	            XSSFCell cell = row.getCell(j);
	            org.apache.poi.ss.usermodel.CellType cellType = cell.getCellType();

	            switch (cellType) {
	                case STRING:
	                    data1[i][j] = cell.getStringCellValue();
	                    break;
	                case NUMERIC:
	                    data1[i][j] = Integer.toString((int) cell.getNumericCellValue());
	                    break;
	                case BOOLEAN:
	                    data1[i][j] = cell.getBooleanCellValue();
	                    break;
	            }

	        }

	    }
	    return data1;
	}

}
