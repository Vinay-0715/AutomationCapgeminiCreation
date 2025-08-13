package csvFile;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import au.com.bytecode.opencsv.CSVReader;

public class ReadInfoFrimCsv {
	
	
	public static void main(String[] args) throws IOException {
		
		
		FileReader fr= new FileReader(".\\src\\test\\resources\\names.csv");
		
		CSVReader cr= new CSVReader(fr);
		
		
		Map<String, String> csvmap=new HashMap<>();
		
		
		String [] csvArr;
		
		while((csvArr=cr.readNext())!=null)
		{
			if(csvArr.length>=2)
			{
				String Key= csvArr[0].trim();
				
				String value= csvArr[1].trim();
				csvmap.put(Key, value);
				
			}
		}
		
		
		String name=csvmap.get("vinay");
		
		System.out.println(name);
		cr.close();	
		
		
		
		
		
		
		
		
	}

}
