package genericeUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * this is an utility class which deals with excel file
 * @author SANJAY K
 * @version 25-12-13
 */

public class ExcelUtility {
	/**
	 * this is generic method to fetch single cell data from excel file
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getSingleCellDataFromExcelFile(String sheetName,int rowIndex,int cellIndex) throws Exception {
		FileInputStream fis=new FileInputStream(Ipathutility.excelpath);
		Workbook wb =WorkbookFactory.create(fis);
		Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		DataFormatter df=new DataFormatter();
		String v=df.formatCellValue(c);
		return v;

	}
	/**
	 * 
	 * @param sheetname
	 * @param startRow
	 * @param startCellIndex
	 * @return
	 * @throws Exception
	 */
	public List<String>getMultipleDataFromExcel(String sheetname ,int startRow,int startCellIndex) throws Exception{
		FileInputStream fis=new FileInputStream(Ipathutility.excelpath);
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetname);
		DataFormatter df =new DataFormatter();
		List<String> a=new ArrayList<>();
		for(int i=startRow;i<=sh.getLastRowNum();i++)
		{
			Row r=sh.getRow(i);
			for(int j=startCellIndex;j<r.getLastCellNum();j++) {
				Cell c=r.getCell(j);
				String v=df.formatCellValue(c);
				a.add(v);
			}
		}
		return a;
	} 
	/**
	 * this is generic method to write Data To Excel File
	 * @param sheetname
	 * @param rowIndex
	 * @param cellIndex
	 * @param value
	 * @throws Exception
	 */
	public void writeDataToExcel(String sheetname,int rowIndex,int cellIndex,String value) throws Exception{
	FileInputStream fis=new FileInputStream("Ipathutility.excelpath");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet(sheetname);
	Row r=sh.createRow(rowIndex);
	Cell cell=r.createCell(cellIndex);
	cell.setCellValue(value);
	
	FileOutputStream fos=new FileOutputStream("Ipathutility.excelpath");
	wb.write(fos);
	}



}
