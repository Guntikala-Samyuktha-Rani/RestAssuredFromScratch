package api.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {

	String path;

	public XLUtility(String path) {
		this.path = path;
	}

	// Get Row Count
	public int getRowCount(String sheetName) throws IOException {

		FileInputStream fi = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fi);

		XSSFSheet sheet = workbook.getSheet(sheetName);

		int rowCount = sheet.getLastRowNum();

		workbook.close();
		fi.close();

		return rowCount;
	}

	// Get Cell Count
	public int getCellCount(String sheetName, int rowNum) throws IOException {

		FileInputStream fi = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fi);

		XSSFSheet sheet = workbook.getSheet(sheetName);
		XSSFRow row = sheet.getRow(rowNum);

		int cellCount = row.getLastCellNum();

		workbook.close();
		fi.close();

		return cellCount;
	}

	// Get Cell Data
	public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {

		FileInputStream fi = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fi);

		XSSFSheet sheet = workbook.getSheet(sheetName);
		XSSFRow row = sheet.getRow(rowNum);
		XSSFCell cell = row.getCell(colNum);

		String data;

		try {
			DataFormatter formatter = new DataFormatter();
			data = formatter.formatCellValue(cell);
		} catch (Exception e) {
			data = "";
		}

		workbook.close();
		fi.close();

		return data;
	}

	// Set Cell Data
	public void setCellData(String sheetName, int rowNum, int colNum, String data) throws IOException {

		FileInputStream fi = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fi);

		XSSFSheet sheet = workbook.getSheet(sheetName);

		XSSFRow row = sheet.getRow(rowNum);

		if (row == null)
			row = sheet.createRow(rowNum);

		XSSFCell cell = row.getCell(colNum);

		if (cell == null)
			cell = row.createCell(colNum);

		cell.setCellValue(data);

		FileOutputStream fo = new FileOutputStream(path);

		workbook.write(fo);

		workbook.close();
		fi.close();
		fo.close();
	}
}