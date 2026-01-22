package genericeUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * this is an utility class which deals with properties fille
 * @author SANJAY K
 * @version 25-12-11
 */
public class PropertiesUtilty {
	/**
	 * this is generic method to fetch data from properties file
	 * @param key
	 * @return
	 * @throws IOException
	 */
	
	public String getDataFromPropertiesFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream(Ipathutility.propertiespath);
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
		
	}

}
