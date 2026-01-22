package pratice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericeUtility.PropertiesUtilty;

public class DataDrivendevelopmentFrameWork {

	public static void main(String[] args) throws IOException {
//		FileInputStream fis= new FileInputStream("D:\\Data\\Data.properties");
//		Properties prop=new Properties();
//		prop.load(fis);
//		String URL=prop.getProperty("url");
//		String UN=prop.getProperty("username");
//		String pwd=prop.getProperty("password");
//		String product=prop.getProperty("product");
//		System.out.println(URL);
//		System.out.println(UN);
//		System.out.println(pwd);
//		System.out.println(product);
//		WebDriver driver=new ChromeDriver();
//		driver.get(URL);
//		driver.findElement(By.name("q")).sendKeys(product,Keys.ENTER);
		PropertiesUtilty putil =new PropertiesUtilty();
		String UN=putil.getDataFromPropertiesFile("username");
		System.out.println(UN);
		String PW=putil.getDataFromPropertiesFile("password");
		System.out.println(PW);
		String URL=putil.getDataFromPropertiesFile("url");
		System.out.println(URL);
		WebDriver driver=new ChromeDriver();
		driver.get(URL);
	}

}
