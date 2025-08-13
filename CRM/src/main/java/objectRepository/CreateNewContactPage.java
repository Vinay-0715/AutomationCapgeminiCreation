package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewContactPage {
	
	
	@FindBy(name = "lastname")
	private WebElement lastNameTextfield;
	
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	
	
	
	public CreateNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}


	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}


	public WebElement getSaveButton() {
		return saveButton;
	}
	

	
	
	
	
	

}
