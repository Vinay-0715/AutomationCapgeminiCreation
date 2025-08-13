package assighnments;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class MakeMyTripExecution {
	
	
	
	@Test
	public void sample()
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		driver.get("https://www.makemytrip.com/");
		
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		while(true)
		{
		try {
			
				
			
			driver.findElement(By.xpath("//div[text()='December 2025']/../..//p[text()='25']")).click();
			break;
			
			
		} catch (Exception e) {
			
			driver.findElement(By.xpath("//span[@class='DayPicker-NavButton DayPicker-NavButton--next']")).click();
		
			
		}
		}
		
		
	}

}
