package genericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebdriverUtilities {
	
	 Actions act;
	 
	 JavascriptExecutor js;
	 
	
	
	
	
	
	public void moveToElement(WebDriver driver, WebElement ele) {
		Actions s = new Actions(driver);
		s.moveToElement(ele).perform();

	}
	
	public void TakeSSWebPage(WebDriver driver, String filepath) throws IOException {
		TakesScreenshot ts= (TakesScreenshot) driver;
		
		File temp = ts.getScreenshotAs(OutputType.FILE);
		
		File perm = new File(filepath);
		
		FileHandler.copy(temp, perm);
		

	}
	
	public void TakeSSWebElement( WebElement ele, String path) throws IOException
	{
		File temp=ele.getScreenshotAs(OutputType.FILE);
		File Perm= new File(path);
		FileHandler.copy(temp, Perm);
		
		
	}
	public void selectDropDownByindex(WebElement ele, int index)
	{
		Select s= new Select(ele);
		s.selectByIndex(index);	
		
	}
	
	public void selectDropDownByVisibleText(WebElement ele, String visibleText)
	{
		Select s= new Select(ele);
		s.selectByVisibleText(visibleText);
	}
	
	public void selectDropDownByValue(WebElement ele,String Value)
	{
		Select s = new Select(ele);
		s.selectByValue(Value);
	}
	
	public Actions ActionsObj(WebDriver driver)
	{
		 act = new Actions(driver);
		return act;
		
	}
	
	public void MoveToelementByEle(WebDriver driver, WebElement ele)
	{
		 act=ActionsObj(driver);
		act.moveToElement(ele).perform();
		
	}
	
	public void scrollToElement(WebDriver driver, WebElement ele)
	{
		 act= ActionsObj(driver);
		act.scrollToElement(ele).perform();
	}
	
	public void DoubleClickElement(WebDriver driver,WebElement ele)
	{
		Actions act= ActionsObj(driver);
		act.doubleClick(ele).perform();
	}
	
	public void DragAndDrop(WebDriver driver, WebElement eleToDrop, WebElement eleLocation   )
	{
		 Actions act= ActionsObj(driver);
		act.dragAndDrop(eleToDrop, eleLocation).perform();
		
	}
	
	public void rightClickOnElement(WebDriver driver, WebElement ele)
	{
	     Actions act=ActionsObj(driver);  
		act.contextClick(ele).perform();	
		
	}
	
	public void clickByJS(WebDriver driver, WebElement ele)
	{
		js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()",ele);
		
		
	}
	
	

}
