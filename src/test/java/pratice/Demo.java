package pratice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import POMClass.ContactsPage;
import POMClass.CreateNewContactsPage;
import POMClass.CreateNewLeadsPage;
import POMClass.HomePage;
import POMClass.LeadsPage;
import POMClass.LoginPage;
import genericeUtility.ExcelUtility;
import genericeUtility.PropertiesUtilty;
import genericeUtility.SeleniumUtility;

public class Demo {

	public static void main(String[] args) throws Exception {
		SeleniumUtility sUtil=new SeleniumUtility();
		PropertiesUtilty pUtil=new PropertiesUtilty();
		WebDriver driver=new ChromeDriver();
		sUtil.maximizeWindow(driver);
		sUtil.implicityWait(driver, 15);
		String URL=pUtil.getDataFromPropertiesFile("url");
		String UN=pUtil.getDataFromPropertiesFile("username");
		String PWD=pUtil.getDataFromPropertiesFile("password");
		sUtil.accesApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
		lp.LoginToApplication(UN, PWD);
		HomePage hp=new HomePage(driver);
		hp.clickLeadmenu();
		LeadsPage L = new LeadsPage(driver);
		L.clickOnIcon();
		ExcelUtility ex = new ExcelUtility();
		String fristname=ex.getSingleCellDataFromExcelFile("Leads",1, 1);
		String lastname=ex.getSingleCellDataFromExcelFile("Leads",1, 2);
		String company=ex.getSingleCellDataFromExcelFile("Leads",1,3);
		CreateNewLeadsPage clp = new CreateNewLeadsPage(driver);
		clp.createNewLeadsPage(fristname, lastname, company);
		L.clickOnIcon();
		/*String la=ex.getSingleCellDataFromExcelFile("Leads",4,1);
		String co=ex.getSingleCellDataFromExcelFile("Leads", 4, 2);
		String ti=ex.getSingleCellDataFromExcelFile("Leads", 4, 3);
		String ld=ex.getSingleCellDataFromExcelFile("Leads", 4, 4);
		String mo=ex.getSingleCellDataFromExcelFile("Leads", 4, 5);
		clp.createNewLeadsPage(la,co,ti,ld,mo);
		L.clickOnIcon();
		String ln=ex.getSingleCellDataFromExcelFile("Leads",7,1);
		String cc=ex.getSingleCellDataFromExcelFile("Leads",7,2);
		String tt=ex.getSingleCellDataFromExcelFile("Leads",7,3);
		String mm=ex.getSingleCellDataFromExcelFile("Leads",7,4);
		String ee=ex.getSingleCellDataFromExcelFile("Leads",7,5);
		String ci=ex.getSingleCellDataFromExcelFile("Leads",7,6);
		String ss=ex.getSingleCellDataFromExcelFile("Leads",7,7);
		clp.createNewLeadsPage(ln,cc, tt,mm, ee,ci,ss);
		hp.clickonContactMenu();
		ContactsPage c2 = new ContactsPage(driver);
		c2.clickOnIcon();
		String ff=ex.getSingleCellDataFromExcelFile("Contacts",1,1);
		String ll=ex.getSingleCellDataFromExcelFile("Contacts",1,2);
		String t1=ex.getSingleCellDataFromExcelFile("Contacts",1,3);
		CreateNewContactsPage cnp = new CreateNewContactsPage(driver);
		cnp.createNewContacts(ff, ll, t1);
		c2.clickOnIcon();
		String l2=ex.getSingleCellDataFromExcelFile("Contacts", 4, 1);
		String c3=ex.getSingleCellDataFromExcelFile("Contacts", 4, 2);
		String t4=ex.getSingleCellDataFromExcelFile("Contacts", 4, 3);
		String ls1=ex.getSingleCellDataFromExcelFile("Contacts", 4, 4);
	//	String m2=ex.getSingleCellDataFromExcelFile("Contacts", 4, 5);
		cnp.createNewContacts(l2,c3,t4, ls1);
		
	//	hp.signOutoption(driver);
		//driver.quit();*/
		
		
	}

}
