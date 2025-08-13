package automationTestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassAutomation.BaseClassAutomation;
import genericUtlilityAutomation.ExcelFileUtility;
import genericUtlilityAutomation.ProductsPage;
import genericUtlilityAutomation.WebdriverUtility;
import objectRepositoryAutomation.SpeficProductPage;
import objectRepositoryAutomation.WelcomePage;

public class AddProductToCart extends BaseClassAutomation {
	
	
	@Test
	public void itemsInCart() throws EncryptedDocumentException, IOException, InterruptedException
	{
		
		WelcomePage wp= new WelcomePage(driver);
		wp.getProductsLink().click();
		ProductsPage pp= new ProductsPage(driver);
		
		ExcelFileUtility ef= new ExcelFileUtility();
		String productname=ef.getStringCellValueAutomation("Products", 1, 0);
		
		
		
		pp.getSearchTextfield().sendKeys(productname);
		Thread.sleep(1000);
		
		pp.getSearchbutton().click();
		
		SpeficProductPage spp = new SpeficProductPage(driver);
		
		
		WebdriverUtility wu= new WebdriverUtility();
		
		 WebElement firstproduct = spp.getFirstAddToCartButton();
		
		
		wu.scrollToElementActions(driver,firstproduct );
		
		
		
		wu.scrollToElementActions(driver, spp.getBrandLink());
		wu.mouseHoverElementActions(driver, spp.getFirstProduct());
		
		Thread.sleep(2000);
		
		WebElement firsProductbutton= spp.getFirstProduct();
		
		wu.mouseHoverElementActions(driver, firsProductbutton);
		
		
		
		
		wu.WebdriverWait(driver,firstproduct );
		Thread.sleep(3000);
		
		firstproduct.click();
		
		
		
		
		
		
	}

}
