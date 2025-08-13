package ebayAssignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ebay {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		driver.get("https://www.ebay.com/");
		
		driver.findElement(By.xpath("//input[@title='Search']")).sendKeys("Mobiles", Keys.ENTER);
		
		String mainwindow=driver.getWindowHandle();
		
		
		driver.findElement(By.xpath("//span[contains(text(),'Original Motorola RAZR V3 Unlocked GSM 2G Quad Band Mini-SIM Retro Flip Phone')]")).click();
		
		
		Set<String> allwindows = driver.getWindowHandles();
		
		allwindows.remove(mainwindow);
		
		for(String s: allwindows)
		{
			driver.switchTo().window(s);
			break;
		}
		
		
		
		driver.findElement(By.xpath("(//a[@class=\"ux-call-to-action fake-btn fake-btn--fluid fake-btn--large fake-btn--secondary\"])[2]")).click();
		
		
		driver.findElement(By.xpath("(//span[text()='Select'])[1]")).click();
		
		driver.findElement(By.xpath("//span[text()='Blue ']")).click();
		
		driver.findElement(By.xpath("//a[@id='atcBtn_btn_1']")).click();
		Thread.sleep(3000);
		
		WebElement sselement = driver.findElement(By.xpath("//div[@class='lightbox-dialog__window lightbox-dialog__window--animate keyboard-trap--active']"));
		
		File temp = sselement.getScreenshotAs(OutputType.FILE);
		
		File perm = new File("./screenshot/assign2.png");
		
		org.openqa.selenium.io.FileHandler.copy(temp, perm);
		
		
		
		
		
		
	}

}
