package utility;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	static Properties properties = new Properties();
	
	public static void readConfig() throws IOException
	{
		
		FileReader file = new FileReader("F:\\MyWorkSpace\\POM_Deepthi\\src\\test\\resources\\ConfigData.properties");
		properties.load(file);
		
	}
	
	public static String getPropertyValue(String key)
	{
		return properties.getProperty(key);
		
	}
	
	
	

}
