package com.saucedemo.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	private static String excelFilePath=".\\src\\test\\resources\\SauceDemoTestdata.xlsx";
	 
	
	private static ThreadLocal<XSSFWorkbook> workbk=new ThreadLocal<>();
	private static ThreadLocal<XSSFSheet> sheets=new ThreadLocal<>();
	//function fetch the sheetname from excel
	
	public static void setWorkbook(XSSFWorkbook book) {
		workbk.set(book);
	}
	
	public static XSSFWorkbook getWorkbook() {
		return workbk.get();
	}
	
	public static void setSheet(XSSFSheet sheet) {
		sheets.set(sheet);
	}
	
	public static XSSFSheet getWorkbookSheet() {
		return sheets.get();
	}
	
	public static void fetchSheetName(String sheetName) throws IOException {
		FileInputStream fis=new FileInputStream(excelFilePath);
		setWorkbook(new XSSFWorkbook(fis));
		setSheet(getWorkbook().getSheet(sheetName));
		
	}
	
	//the method get the number of rows in the excel sheet
	
	public static int getRowNumber(String sheetName) {	
		return getWorkbookSheet().getPhysicalNumberOfRows();
	}
	
	// method to fetch the number of column in the a row
	public static int getCellNumbers(String sheetName) {
			return getWorkbookSheet().getRow(0).getLastCellNum();
		
	}
	
	
	//method to fetch the all cell data and store as object array
	public static Object[][] fetchTestData(String sheetName) throws Exception {
		try {
			fetchSheetName(sheetName);
		} catch (IOException e) {
			throw new RuntimeException("Excel Not Found /Please check the sheet once");
		}
		XSSFRow row=null;
		XSSFCell cell=null;
		int rowNumber=0;
		int columnNumber=0;
		
		if(getWorkbookSheet()!=null) {
			rowNumber=getRowNumber(sheetName);
			columnNumber=getCellNumbers(sheetName);
			//check for rownumber and cell number exist
			if(rowNumber!=0 && columnNumber!=0) {
				String [][] testData=new String[rowNumber-1][columnNumber];
				DataFormatter dataform=new DataFormatter();
				
				for(int i=1;i<rowNumber;i++) {
					row=getWorkbookSheet().getRow(i);
					for(int j=0;j<columnNumber;j++) {
						cell=row.getCell(j);
						if(cell!=null && cell.getCellType()!=CellType.BLANK) {
							testData[i-1][j]=dataform.formatCellValue(cell);
						}
						else {
							testData[i-1][j]="";
						}
					}
				}
				
				getWorkbook().close();
				sheets.remove();
				workbk.remove();
				return testData;
				
			}
			else {
				throw new IllegalStateException("Provided Data is not in the row and column format...");
			}
		}
		else {
			throw new IllegalStateException("Empty Sheet");
		}
	}
	
	
	

}
