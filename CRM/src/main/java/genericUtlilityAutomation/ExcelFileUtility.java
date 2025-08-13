package genericUtlilityAutomation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
	
	public String getStringCellValueAutomation(String sheetname, int row, int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream fip= new FileInputStream(".\\src\\test\\resources\\AutomationTest.xlsx");
		
		Workbook wb=WorkbookFactory.create(fip);
		
		return wb.getSheet(sheetname).getRow(row).getCell(cell).getStringCellValue();
		
	}

}
