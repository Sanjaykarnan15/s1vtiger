package pratice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class FetchingDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		FileInputStream fil =new FileInputStream("D:\\Data\\data2.xlsx");
		Workbook wb= WorkbookFactory.create(fil);
		Sheet sh =wb.getSheet("FISH");
		Row r=sh.getRow(3);
		Cell cell=r.getCell(1);
		String value=cell.getStringCellValue();
		System.out.println(value);
	}

}
