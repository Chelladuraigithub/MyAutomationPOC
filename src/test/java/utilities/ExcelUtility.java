package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility 
{
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	String path;
	public ExcelUtility(String path)
	{
		this.path = path;
	}
	 public int getRowCount(String sheetName) throws IOException
		{
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetName);
			int rowcount = sheet.getLastRowNum();
			workbook.close();
			fi.close();
			return rowcount;
		}
		
	public int getCellCount(String sheetName, int rownum) throws IOException
		{
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			sheet = workbook.getSheet(sheetName);
			row = sheet.getRow(rownum);
			int cellcount = row.getLastCellNum();
			workbook.close();
			fi.close();
			return cellcount;
		}
	
	public String getCellValue(String sheetName, int rownum , int colnum) throws IOException
	{
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		if (row == null) return "";
		cell = row.getCell(colnum);
		if (cell == null) return "";
		
		DataFormatter formatter = new DataFormatter();
		String data;
		
		try
		{
			data = formatter.formatCellValue(cell);//Return the formatted value of cell as a string format
		}
		catch(Exception e)
		{
			data = "";
		}
		
		workbook.close();
		fi.close();
		return data;
	}
}
