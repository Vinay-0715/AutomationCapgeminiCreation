package assighnments;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WoodenStreet {
	
	
	public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.woodenstreet.com/");
		
		
		try
		{
			while(true)
			{
		
			driver.findElement(By.xpath("(//img[@alt=\"modal-close-img\" and @loading='lazy'])[1]")).click();
			break;
			}
		}
		
		catch (NoSuchElementException e) {
			Thread.sleep(1000);
			
			
		}
		
		
		
		
		
	
}

}
