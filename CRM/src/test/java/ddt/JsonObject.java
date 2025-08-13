package ddt;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.google.gson.JsonParser;



public class JsonObject {
	
	public static void main(String[] args) throws IOException, ParseException {
		
		FileReader fr = new FileReader(".\\src\\test\\resources\\Mycredential.json");
		JSONParser javaObj= new JSONParser();
		Object jsonobj = javaObj.parse(fr);
		JSONObject json= (JSONObject) jsonobj;
		
	String name=json.get("Name").toString();
		
		
		
	
	}
	

}
