package webdriver_methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class ToLEarnGetMEthod {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop",Keys.ENTER);
		
		driver.findElement(By.xpath("(//div[@class=\"puis-card-container s-card-container s-overflow-hidden aok-relative puis-include-content-margin puis puis-v1u8br3hx2bd8v290wilhdjdbqo s-latency-cf-section puis-card-border\"])[1]")).click();
		System.out.println(driver.findElement(By.xpath("(//span[@class=\"a-price-whole\"])[1]")).getText());
		
		
		
	}

}
