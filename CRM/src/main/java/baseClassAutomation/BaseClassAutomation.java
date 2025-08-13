package baseClassAutomation;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import genericUtlilityAutomation.PropertiesUtility;

public class BaseClassAutomation {
	public WebDriver driver;
	
	
	
	@BeforeClass
	public void  launchBrowserAndNavigate() throws IOException
	{
		
		 driver = new ChromeDriver();
		 
		 driver.manage().window().maximize();
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 
		 
		 PropertiesUtility p = new PropertiesUtility();
		 
		 String url=p.readStringFromProperties("URL");
		 
		 driver.get(url);
		 Reporter.log("Browser lauched and navigated to URL",true);
		 
		 
		
		
	}
	
	@AfterClass
	public void closeBrowser()
	{
		//driver.close();
		Reporter.log("browser is closed",true);
	}

}
