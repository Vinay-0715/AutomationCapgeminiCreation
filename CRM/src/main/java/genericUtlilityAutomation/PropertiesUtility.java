package genericUtlilityAutomation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	
	
	public String readStringFromProperties(String Key) throws IOException
	{
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\PRopertiesAutomation.properties");
		
		Properties p = new Properties();
		
		p.load(fis);
		
		return p.getProperty(Key);
		
		
		
	}

}
