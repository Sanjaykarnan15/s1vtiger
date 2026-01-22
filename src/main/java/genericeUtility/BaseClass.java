package genericeUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import POMClass.HomePage;
import POMClass.LoginPage;

public class BaseClass {
	public SeleniumUtility sutil= new SeleniumUtility();
	public PropertiesUtilty putil=new PropertiesUtilty();
	public ExcelUtility eutil=new ExcelUtility();
	public WebDriver driver;
	public static WebDriver sDriver;
	@BeforeSuite(alwaysRun = true)
	public void createDBConnection() {
		System.out.println("DB connection created");
	}
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void launchBrowser(@Optional("chrome") String BROWSER) throws IOException {
		if(BROWSER.equals("chrome"))
			driver = new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver = new EdgeDriver();
		else if(BROWSER.equals("firefox"))
			driver = new FirefoxDriver();
		else
			driver = new ChromeDriver();
		sDriver=driver; //used for listeners
		sutil.maximizeWindow(driver);
		sutil.implicityWait(driver, 15);
		String URL = putil.getDataFromPropertiesFile("url");
		sutil.accesApplication(driver, URL);
		System.out.println("Browser launched successfully");
	}
	@BeforeMethod(alwaysRun = true)
	public void loginToApplication() throws Exception{
		String un=putil.getDataFromPropertiesFile("username");
		String pwd=putil.getDataFromPropertiesFile("password");
		LoginPage lp=new LoginPage(driver);
		lp.LoginToApplication(un, pwd);
		System.out.println("Login done Successfully");
	}
	@AfterMethod(alwaysRun = true)
	public void logoutOperation() {
		HomePage hp = new HomePage(driver);
		hp.signOutoption(driver);
		System.out.println("logout done successfully");
	}
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
		System.out.println("browser closed succesfully");
	}
	@AfterSuite(alwaysRun = true)
	public void closeDBConnection() {
		System.out.println("DB connection closed");
	}
	
			
}
