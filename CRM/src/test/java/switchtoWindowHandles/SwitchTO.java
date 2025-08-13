package switchtoWindowHandles;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTO {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.partialLinkText("YouTube")).click();
		
		String parentwindow=driver.getWindowHandle();
		
		
		Set<String> allWindows = driver.getWindowHandles();
		allWindows.remove(parentwindow)
;		
		for(String wind: allWindows)
		{
			driver.switchTo().window(wind);
			Thread.sleep(2000);
			driver.close();
			
			
		}
		
		driver.switchTo().window(parentwindow);
		Thread.sleep(2000);
		driver.close();
		System.out.println("Execution completed");
	}

}
