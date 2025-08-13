package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
	
	
	
	@FindBy(name = "user_name")
	private WebElement usernameTextfield;
	
	
	@FindBy(name="user_password")
	private WebElement passwordTExtfield;
	
	@FindBy(id = "submitButton")
	private  WebElement loginButton;
	
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getUsernameTextfield() {
		return usernameTextfield;
	}


	public WebElement getPasswordTExtfield() {
		return passwordTExtfield;
	}


	public WebElement getLoginButton() {
		return loginButton;
	}
	
	
	

}
