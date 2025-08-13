package genericUtlilityAutomation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {
	
	
	public void mouseHoverElementActions(WebDriver driver, WebElement ele )
	{
		Actions act= new Actions(driver);
		
		act.moveToElement(ele).perform();
		
	}
	
	
	public void WebdriverWait(WebDriver driver, WebElement ele)
	{
		WebDriverWait wb = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		wb.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void scrollToElementActions(WebDriver driver, WebElement ele )
	{
		Actions act= new Actions(driver);
		
		act.scrollToElement(ele).perform();;
		
	}
	
	

}
