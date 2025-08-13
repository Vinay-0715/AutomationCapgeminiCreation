package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(partialLinkText = "Contacts")
	private WebElement contactsLink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileIcon;
	
	@FindBy(xpath = "//a[text()='Sign Out']")
	private WebElement signoutLink;
	
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getContactsLink() {
		return contactsLink;
	}


	public WebElement getProfileIcon() {
		return profileIcon;
	}


	public WebElement getSignoutLink() {
		return signoutLink;
	}
	
	

	

	
	

}
