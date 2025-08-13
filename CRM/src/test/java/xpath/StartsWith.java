package xpath;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class StartsWith {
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
		
		driver.findElement(By.xpath("(//p[@class='style_sofasettext__1Gl48'])[1]")).click();
		
		
		
		 driver.findElement(By.xpath("//p[@class='style_sofasettext__1Gl48']")).click();
		 
		 
		driver.findElement(By.xpath("(//h3[@class=\"text-secondarytext text-font12 md:text-font14 font-pangramregular mt-1 tracking-wide line-clamp-2 min-h-8 md:min-h-9 group-hover:text-primaryBglight transition-all\"])[1]")).click();
		
		
		driver.findElement(By.xpath("//button[@class=\"w-full md:max-w-80 px-6 py-3 !border border-primaryBg bg-primaryBg text-white uppercase text-base md:text-lg font-pangrammedium rounded-[4px] transition line-clamp-1\"]")).click();
		
		Thread.sleep(3000);
		
		
		
		
		

		
		
		;
		
		
		
	
		
		
		
	
		
		
	}

}
