package objectRepositoryAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SpeficProductPage {
	
	@FindBy(xpath = "(//div[@class='productinfo text-center'])[1]")
	private WebElement firstProduct;
	
	@FindBy(xpath = "(//div[@class='productinfo text-center'])[2]")
	private WebElement seondPRoduct;
	
	@FindBy(xpath ="(//a[@data-product-id=\"2\"])")
	private WebElement firstAddToCartButton;
	
	@FindBy(xpath = "(//span[@class=\"pull-right\"])[8]")
	private WebElement brandLink;
	
	
	public SpeficProductPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}


	public WebElement getFirstProduct() {
		return firstProduct;
	}


	public WebElement getSeondPRoduct() {
		return seondPRoduct;
	}


	public WebElement getFirstAddToCartButton() {
		return firstAddToCartButton;
	}


	public WebElement getBrandLink() {
		return brandLink;
	}
	
	
	
	
	
	
	
	
	
	

}
