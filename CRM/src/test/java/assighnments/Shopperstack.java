package assighnments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Shopperstack {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://shoppersstack.com/products_page/57");
		driver.findElement(By.id("Check Delivery")).sendKeys("581110",Keys.ENTER);
		WebElement check = driver.findElement(By.id("Check"));
		
		WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(15));
		w.until(ExpectedConditions.elementToBeClickable(check)).click();
		
		System.out.println(driver.findElement(By.xpath("//p[text()='Not Deliveriable.']")).getText());
	
		
	}


}
