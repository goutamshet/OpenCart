package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilities {
	
	public FileInputStream is;
	public FileOutputStream os;
	public XSSFWorkbook wb;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public XSSFCellStyle style;
	String path;
	
	public ExcelUtilities(String path) {
		this.path = path;
	}
	
	public  int getRowCount(String sheetName) throws IOException {
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		sheet = wb.getSheet(sheetName);
		int rowCount = sheet.getLastRowNum();
		wb.close();
		is.close();
		return rowCount;
	}
	
	public int getColumnCount(String sheetName, int rowNum) throws IOException {
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		int cellCount = row.getLastCellNum();
		wb.close();
		is.close();
		return cellCount;
	}
	
	public String getCellValue(String sheetName, int rowNum, int cellNum) throws IOException {
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(cellNum);
		String data;
		try {
			//data = cell.toString();
			DataFormatter dataFormatter = new DataFormatter();
			data = dataFormatter.formatCellValue(cell); // returns formatted cell value in string
		}catch (Exception e) {
			data = "";
		}
	
		wb.close();
		is.close();
		return data;
	}
	
	public void setCellValue(String sheetName, int rowNum, int cellNum, String data) throws IOException {
		
		File file = new File(path);
		if(!file.exists()) {
			wb = new XSSFWorkbook();
			os = new FileOutputStream(file);
			wb.write(os);
		}
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		
		if(wb.getSheetIndex(sheetName) == -1) {

			// if sheet doesn't exist
			wb.createSheet(sheetName);
			sheet = wb.getSheet(sheetName);
		}
		
		if(sheet.getRow(rowNum)==null) {
			sheet.createRow(rowNum);
		}
		
		row = sheet.getRow(rowNum);
		cell = row.getCell(cellNum);
		
	    cell.setCellValue(data);
	    os = new FileOutputStream(path);
	    wb.write(os);
		wb.close();
		os.close();
		is.close();
		// we do reading and write to same sheet
	}
	
	public void fillGreenColor( String sheetName, int rowNum, int cellNum) throws IOException {
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(cellNum);
		style = wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
	    os = new FileOutputStream(path);
	    wb.write(os);
		wb.close();
		os.close();
		is.close();
		// we do reading and write to same sheet
	}
	
	public void fillRedColor(String sheetName, int rowNum, int cellNum) throws IOException {
		is = new FileInputStream(path);
		wb = new XSSFWorkbook(is);
		sheet = wb.getSheet(sheetName);
		row = sheet.getRow(rowNum);
		cell = row.getCell(cellNum);
		style = wb.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		cell.setCellStyle(style);
	    os = new FileOutputStream(path);
	    wb.write(os);
		wb.close();
		os.close();
		is.close();
		// we do reading and write to same sheet
	}
}

