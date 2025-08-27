package generic_Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class PropertiesFileUtility {
	
	public String readDataFromPropertiesFileUtility(String key) throws IOException {
	   FileInputStream fis=new FileInputStream("./src/test/resources/wonderla.properties");
	   Properties prop=new Properties();
	   prop.load(fis);
	   String data=prop.getProperty(key);
	   return data;
		
	}

}
