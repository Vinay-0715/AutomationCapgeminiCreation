package assighnments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EaseMyTrip {
	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver();
	
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://www.easemytrip.com/");
	
	driver.findElement(By.id("ddate")).click();
	
	driver.switchTo().frame("iFrame1");
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	WebElement date = driver.findElement(By.xpath("//img[@onclick=\"NextPrevClick('nxtMnt')\"]"));
	
	
	
	
	
	try {
		while(true)
		{
			js.executeScript("arguments[0].click()", date);
		
		break;
		}
	} catch (Exception e) {
		driver.findElement(By.id("img2Nex")).click();
		
	}
	
	
		
		
	}

}
