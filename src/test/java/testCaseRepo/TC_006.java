package testCaseRepo;

import org.testng.annotations.Test;

import POMClass.ContactsPage;
import POMClass.CreateNewContactsPage;
import POMClass.HomePage;
import genericeUtility.BaseClass;

public class TC_006 extends BaseClass{
	@Test(groups = {"regression"})
	public void CON_006() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickonContactMenu();
		ContactsPage cp= new ContactsPage(driver);
		cp.clickOnIcon();
		String lName=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 1);
		String department=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 2);
		String email=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 3);
		String mailingcity=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 4);
		String mailingstate=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 5);
		String mailingcountry=eutil.getSingleCellDataFromExcelFile("Contacts", 7, 6);
        CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
        cncp.createNewContacts(lName, department, email, mailingcity, mailingstate, mailingcountry);
        
		
		
	}


}
