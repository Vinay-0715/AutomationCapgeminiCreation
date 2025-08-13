package ebayAssignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {
	
	
	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		
		driver.get("https://www.flipkart.com/");
		
		List<WebElement> icons = driver.findElements(By.xpath("//a[@class='_1ch8e_']"));
		int count=0;
		List<WebElement> names= driver.findElements(By.xpath("//span[@class=\'_1XjE3T\']"));
		
		
		
		
		for(WebElement ele: icons)
		{
			File temp = ele.getScreenshotAs(OutputType.FILE);
			File perm= new File("./product/"+names.get(count++).getText()+".png");
			org.openqa.selenium.io.FileHandler.copy(temp, perm);
			
			
		}
		
		
		
		
		
		
		
	}

}
