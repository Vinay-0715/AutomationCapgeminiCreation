package genericUtility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.Assert;

public class ExcelUtilities {
	
	
	public String getStringCellValueExcel(String sheetname, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream(".\\\\src\\\\test\\\\resources\\\\ContactModuleTestData.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		return wb.getSheet(sheetname).getRow(row).getCell(cell).getStringCellValue();
		
		
		
		
		
		}
	
	
	
	
	

}
