package pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import POMClass.CreateNewContactsPage;
import POMClass.HomePage;
import POMClass.LeadsPage;
import POMClass.LoginPage;
import genericeUtility.ExcelUtility;
import genericeUtility.PropertiesUtilty;
import genericeUtility.SeleniumUtility;

public class TC_001Partice {
	@Test
	public void testCases() throws Exception {
		WebDriver driver=new ChromeDriver();
		SeleniumUtility  su= new SeleniumUtility();
		PropertiesUtilty pu = new PropertiesUtilty();
		String URl=pu.getDataFromPropertiesFile("url");
		String un=pu.getDataFromPropertiesFile("username");
		String pa=pu.getDataFromPropertiesFile("password");
		su.maximizeWindow(driver);
		su.implicityWait(driver, 20);
		su.accesApplication(driver, URl);
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApplication(un, pa);
		HomePage hp = new HomePage(driver);
		hp.clickLeadmenu();
		LeadsPage lap = new LeadsPage(driver);
		lap.clickOnIcon();
		ExcelUtility ex = new ExcelUtility();
	 CreateNewContactsPage cnp = new CreateNewContactsPage(driver);
	 String fname=ex.getSingleCellDataFromExcelFile("Leads", 1, 1);
	 String lname=ex.getSingleCellDataFromExcelFile("Leads", 1, 2);
	 String company=ex.getSingleCellDataFromExcelFile("Leads", 1, 3);
	 cnp.createNewContacts(fname, lname, company);
	 hp.signOutoption(driver);
	 driver.quit();
	}
	

}
