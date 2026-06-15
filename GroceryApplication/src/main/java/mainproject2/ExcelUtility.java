package mainproject2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	public static FileInputStream f; //non primitive datatype
	public static XSSFWorkbook w;
	public static XSSFSheet s;
	
	public static String readStringData(int i, int j, String sheet) throws IOException
	{
		f= new FileInputStream("C:\\Users\\SIDDARDHA JAYAKUMAR\\eclipse-workspace\\GroceryApplication\\src\\test\\resources\\TestData.xlsx");
		w= new XSSFWorkbook(f);
		s= w.getSheet(sheet);
		
		XSSFRow r=s.getRow(i);
		XSSFCell c=r.getCell(j);
		return c.getStringCellValue();
		//return c.getNumericCellValue();
		
		
	}
	
	public static double readIntegerData(int i, int j, String sheet) throws IOException
	{
		f= new FileInputStream("C:\\Users\\SIDDARDHA JAYAKUMAR\\eclipse-workspace\\GroceryApplication\\src\\test\\resources\\TestData.xlsx");
		w= new XSSFWorkbook(f);
		s= w.getSheet(sheet);
		
		XSSFRow r=s.getRow(i);
		XSSFCell c=r.getCell(j);
		return c.getNumericCellValue();	
	}
	
		

}
