package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PropertiesFileExecution {
	
	
	
	@Test
	public void propertiesFile() throws IOException
	{
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		
		
		
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		
		
		Properties p = new Properties();
		p.load(fis);
		String uRl=p.getProperty("url");
		
		driver.get(uRl);
		
		driver.findElement(By.name("username")).sendKeys(p.getProperty("Username"));
		
		driver.findElement(By.name("password")).sendKeys(p.getProperty("Password"));
		
		driver.findElement(By.id("submit")).click();
		
		
		
		
	}

}
