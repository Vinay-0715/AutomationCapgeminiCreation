package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

import baseClas.BaseClass;
import genericUtility.ExcelUtilities;
import genericUtility.PropertiesUtility;
import genericUtility.WebdriverUtilities;
import objectRepository.ContactInformationPage;
import objectRepository.ContactsPage;
import objectRepository.CreateNewContactPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class CreateContactUsingDDT extends BaseClass {
	
	
	
	
	
	@Test
	public void contact() throws IOException
	{
		ExcelUtilities el= new ExcelUtilities();
		
		String LastName=el.getStringCellValueExcel("contact", 1, 1);
		 
		 
		 
		 //3 click on contact link
		 
		 HomePage hp= new HomePage(driver);
		 
		 hp.getContactsLink().click();
		 
		 ContactsPage cp = new ContactsPage(driver);
		 
		 
		 //4 click on create contact lookup image
		 
		 cp.getCreateContactLookUpImage().click();
		 
		 
		 CreateNewContactPage ccp = new CreateNewContactPage(driver);
		 
		 //5 entering name in name textfield
		 
		 ccp.getLastNameTextfield().sendKeys(LastName);
		 
		 
		 //6 clicking on save button
		 
		 ccp.getSaveButton().click();
		 
		 
		 ContactInformationPage cip = new ContactInformationPage(driver);
		 String nameValidation= cip.getContactValidationText().getText();
		 
		 
		Assert.assertEquals(nameValidation.contains(LastName),true,"The validation is wrong" );	
	}
	
		 
		 
		 
		 
	
	
	

}
