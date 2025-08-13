package chrome;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sdkjasbdka {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/57");
		
		driver.findElement(By.id("compare")).click();
		
		
		
		Set<String> allWindows = driver.getWindowHandles();
		
		
		for(String a: allWindows)
		{
			driver.switchTo().window(a);
			if(!driver.getCurrentUrl().equals("https://www.flipkart.com/"))
			{
				driver.close();
			}
			
		}
	}

}
