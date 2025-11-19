package org.openmrs.demo;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;

public class ExcelUtils {

	public static List<String[]> readDataFromExcel(String excelFilePath, String sheetName) {

		List<String[]> testDataList = new ArrayList<>();
		try {
			FileInputStream fis = new FileInputStream(new File(excelFilePath));
			XSSFWorkbook workBook = new XSSFWorkbook(fis);
			XSSFSheet worksheet = workBook.getSheet(sheetName);

			int rowsCount = worksheet.getLastRowNum();
			int index = 0;

			for (int i = 1; i <= rowsCount; i++) {
				String[] eachRowCountStrArr = new String[worksheet.getRow(i).getLastCellNum()];
				Iterator<Cell> allCell = worksheet.getRow(i).cellIterator();
				while (allCell.hasNext()) {
					Cell eachCell = allCell.next();

					switch (eachCell.getCellType()) {
					case STRING:
						eachRowCountStrArr[index] = eachCell.getStringCellValue();
						break;
					case NUMERIC:
						eachRowCountStrArr[index] = String.valueOf(eachCell.getNumericCellValue());
						break;
					case BOOLEAN:
						eachRowCountStrArr[index] = String.valueOf(eachCell.getBooleanCellValue());
						break;
					case BLANK:
						eachRowCountStrArr[index] = " ";
						break;
					default:
						break;

					}
					index++;
				}
				index = 0;
				testDataList.add(eachRowCountStrArr);
			}
			workBook.close();
			fis.close();
		} catch (Exception e) {

			System.out.println("Exception occured while Reading data from Excel:" + e.getMessage());
		}
		return testDataList;

	}

	public static Iterator<Object[]> readHybridDatafromExcel(String excelFilePath, String sheetName, String method) {
		List<Map<String, String>> testData = null;
		try {
			FileInputStream fis = new FileInputStream(new File(excelFilePath));
			XSSFWorkbook workBook = new XSSFWorkbook(fis);
			XSSFSheet sheet = workBook.getSheet(sheetName);

			testData = getTestDataBySheetAndMethodName(sheet, method);

		} catch (Exception e) {
			System.out.println("Exception occured while read Data from Excel: " + e.getMessage());
		}

		return getTestDataIteratorObjectArray(testData);
	}

	public static List<Map<String, String>> getTestDataBySheetAndMethodName(XSSFSheet sheetName, String method) {
		List<Map<String, String>> testData = new ArrayList<>();

		int startRowNo = getStartRowNum(sheetName, method);
		int endRowNo = getEndRowNum(startRowNo, sheetName, method);

		List<String> allHeaders = getTestDataHeaders(startRowNo, sheetName);

		for (int i = startRowNo + 2; i < endRowNo; i++) {
			Map<String, String> testDataMap = new Hashtable<>();
			Row testDataRow = sheetName.getRow(i);
			Cell cellData;
			for (int j = 0; j < allHeaders.size(); j++) {
				if (allHeaders.get(j).equalsIgnoreCase("CELL NOT FOUND")
						&& allHeaders.get(j).equalsIgnoreCase("CELL DATA NOT FOUND")) {
					cellData = testDataRow.getCell(j, MissingCellPolicy.RETURN_NULL_AND_BLANK);

					if (cellData != null) {
						cellData.setCellType(CellType.STRING);
					}
					if (cellData != null && cellData.getStringCellValue().trim().equals("")) {
						testDataMap.put(allHeaders.get(j), cellData.getStringCellValue());

					}
				}

			}
			testData.add(testDataMap);
		}

		return testData;
	}

	public static int getStartRowNum(XSSFSheet sheetName, String method) {
		try {
			for (int i = 1; i < sheetName.getLastRowNum(); i++) {
				Cell methodCellName = sheetName.getRow(i).getCell(0);
				if (methodCellName != null)
					;
				{
					if (!methodCellName.getStringCellValue().trim().equals("")) {
						if (methodCellName.getStringCellValue().trim().equalsIgnoreCase(method)) {
							return i;
						}
					}
				}
			}

		} catch (Exception e) {
			System.out.println("Exception occured While Fetching Start Row Data from Excel: " + method + " error: "
					+ e.getMessage());
		}

		return 0;
	}

	public static int getEndRowNum(int startRowNo, XSSFSheet sheetName, String method) {

		try {
			for (int i = startRowNo + 1; i < sheetName.getLastRowNum(); i++) {
				Cell methodCellName = sheetName.getRow(i).getCell(0);
				if (methodCellName != null) {

					if (!methodCellName.getStringCellValue().trim().equals("")) {
						if (methodCellName.getStringCellValue().trim().equalsIgnoreCase(method)) {
							return i;
						}
					}
				}
			}
		} catch (Exception e) {
			System.out.println(
					"Exception occured While Fetching E Row Data from Excel: " + method + " error: " + e.getMessage());
		}

		return startRowNo;
	}

	public static List<String> getTestDataHeaders(int startRowNo, XSSFSheet sheetName) {
		List<String> headersList = new ArrayList<>();
		Row coloumnNameRow = sheetName.getRow(startRowNo);
		for (int i = 0; i < coloumnNameRow.getLastCellNum(); i++) {
			Cell dataCell = coloumnNameRow.getCell(i, MissingCellPolicy.RETURN_NULL_AND_BLANK);
			if (dataCell == null) {
				headersList.add("CELL NOT FOUND");
			} else if (dataCell.getStringCellValue().trim().equals("")) {
				headersList.add("CELL DATA NOT FOUND");
			} else {
				dataCell.setCellType(CellType.STRING);
				headersList.add(dataCell.getStringCellValue().trim());
			}
		}
		return headersList;
	}

	public static Iterator<Object[]> getTestDataIteratorObjectArray(List<Map<String, String>> testData) {
		List<Object[]> objectArrayList = new ArrayList<>();

		for (Map<String, String> eachMap : testData) {
			objectArrayList.add(new Object[] { eachMap });
		}

		return objectArrayList.iterator();

	}

}
