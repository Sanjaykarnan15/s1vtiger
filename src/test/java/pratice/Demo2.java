package pratice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POMClass.Home;
import genericeUtility.PropertiesUtilty;
import genericeUtility.SeleniumUtility;

public class Demo2 {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		SeleniumUtility sutil=new SeleniumUtility();
		PropertiesUtilty util=new PropertiesUtilty();
		sutil.maximizeWindow(driver);
		sutil.implicityWait(driver, 15);
		String URl=util.getDataFromPropertiesFile("URL");
		sutil.accesApplication(driver, URl);
		Home h=new Home(driver);
		h.searchbox(driver);
		
		
		
	}

}
