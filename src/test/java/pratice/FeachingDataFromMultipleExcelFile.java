package pratice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.zip.DataFormatException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FeachingDataFromMultipleExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		FileInputStream fis=new FileInputStream("D:\\Data\\data2.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("BIRD");
		DataFormatter df=new DataFormatter();
		for(int i=1;i<=sh.getLastRowNum();i++) {
			Row r=sh.getRow(i);
			for(int j=0;j<r.getLastCellNum();j++) {
				Cell c=r.getCell(j);
				String value=df.formatCellValue(c);
				System.out.print(value+" ");
			}

			System.out.println();
		}
		
		
	}

}
