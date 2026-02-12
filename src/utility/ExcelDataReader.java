package utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class ExcelDataReader {
XSSFWorkbook wb;
public ExcelDataReader() {
	File src = new File("C:\\BootcampSeleniumTesting2026\\ApacheDataReader\\ApacheDataReader\\Book 2.xlsx");
	try {
		FileInputStream fis = new FileInputStream(src);
		wb = new XSSFWorkbook(fis);
	}
	catch(Exception e) {
		System.out.println("Unable to load Xls File "+ e.getMessage());
	}
	}

public String getStringData1(int sheetIndex, int row, int col) {
	return wb.getSheetAt(sheetIndex).getRow(row).getCell(col).getStringCellValue();
}
public String getStringData(String sheetName, int row, int col) {
	return wb.getSheet(sheetName).getRow(row).getCell(col).getStringCellValue();
}
public double getNumericData(String SheetName, int row, int col) {
	return wb.getSheet(SheetName).getRow(row).getCell(col).getNumericCellValue();
}
}
