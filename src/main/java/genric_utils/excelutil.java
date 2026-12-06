
package genric_utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelutil {
	
	public String toReadFromExcel(String sheetname , int rowno , int cellno) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\VIJAYALAKSHMI\\Desktop\\seleniumdemo.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh= wb.getSheet(sheetname);
		String data=sh.getRow(rowno).getCell(cellno).getStringCellValue();
		return data;
		
	}

}
//     <class name="TestNG.Book"/>