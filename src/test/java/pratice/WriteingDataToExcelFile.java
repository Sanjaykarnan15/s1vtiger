package pratice;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericeUtility.ExcelUtility;

public class WriteingDataToExcelFile {

	public static void main(String[] args) throws Exception {
		FileInputStream fis=new FileInputStream("D:\\\\Data\\\\data2.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("name");
		Row r=sh.createRow(0);
		Cell cell=r.createCell(0);
		cell.setCellValue("Sanjay");
		
		FileOutputStream fos=new FileOutputStream("D:\\Data\\data2.xlsx");
		wb.write(fos);
		ExcelUtility ex=new ExcelUtility();
		
		
		
	}

}
