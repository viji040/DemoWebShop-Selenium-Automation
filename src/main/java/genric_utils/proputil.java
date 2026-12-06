
package genric_utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class proputil {

	public String toReadDataFromProp(String key) throws IOException 
	{
	
	FileInputStream fis = new FileInputStream("C:\\Users\\VIJAYALAKSHMI\\Desktop\\demoweb.properties");
	Properties prop= new Properties();
	prop.load(fis);
	String data = prop.getProperty(key);
	return data;
	
	}
}
