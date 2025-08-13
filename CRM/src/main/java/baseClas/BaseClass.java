package baseClas;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.PropertiesUtility;
import genericUtility.WebdriverUtilities;
import objectRepository.HomePage;
import objectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver;
	static WebDriver driver1;
	PropertiesUtility prop;
	
	
	@BeforeSuite
	public void configBS()
	{
		Reporter.log("Established the DB connection",true);
	}
	
	
	@AfterSuite
	public void configAS ()
	{
		Reporter.log("Closed the DB Connection",true);
	}
	
	
	@BeforeTest
	public void configBT()
	{
		Reporter.log("precondition",true);
	}
	
	@AfterTest
	public void configAT()
	{
		Reporter.log("PostCondition",true);
	}
	
	
	@BeforeClass
	public void configBC() throws IOException
	{
		 prop= new PropertiesUtility();
		String browser=prop.getStringProperty("Browser");
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver= new ChromeDriver();		
		}
		
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver= new FirefoxDriver();
		}
		
		else if(browser.equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver();
		}
		else
			driver= new ChromeDriver();
		
		
		driver1=driver;
		
		driver.get(prop.getStringProperty("Url"));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		}
	
	@AfterClass	
	public void configAC()
	{
		
		driver.close();
	}
	
	@BeforeMethod
	public void configBM() throws IOException
	{
		prop = new PropertiesUtility();
		
		
		
		LoginPage lp= new LoginPage(driver);
		
		lp.getUsernameTextfield().sendKeys(prop.getStringProperty("Username"));
		
		lp.getPasswordTExtfield().sendKeys(prop.getStringProperty("Password"));
		
		lp.getLoginButton().click();
		
		
		
		}
	
	@AfterMethod
	public void configAM()
	{
		HomePage hp = new HomePage(driver);
        WebdriverUtilities wdu= new WebdriverUtilities();
		
		// 7 mouseHovering on profile icon
		wdu.moveToElement(driver, hp.getProfileIcon());
		
		
		//8 clicking on signout link
		
		hp.getSignoutLink().click();
		
		
	}
	
	
	
	

}
