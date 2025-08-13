package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	
	
	
	public String getStringProperty(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");
		
		Properties prop= new Properties();
		
		prop.load(fis);
		
      return prop.getProperty(key);
		}
	
	
	
	
	
	

}
