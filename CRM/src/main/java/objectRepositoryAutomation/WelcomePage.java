package objectRepositoryAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	
	
	@FindBy(xpath = "//a[@href='/products']")
	private WebElement productsLink;
	
	
	public WelcomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}


	public WebElement getProductsLink() {
		return productsLink;
	}
	
	
	

}
