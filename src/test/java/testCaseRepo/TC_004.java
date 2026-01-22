package testCaseRepo;

import org.testng.annotations.Test;

import POMClass.ContactsPage;
import POMClass.CreateNewContactsPage;
import POMClass.HomePage;

public class TC_004 extends genericeUtility.BaseClass{

	@Test(groups = {"smoke","sanity"})
	public void CON_001() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickonContactMenu();;
		ContactsPage cp= new ContactsPage(driver);
		cp.clickOnIcon();
		String fName=eutil.getSingleCellDataFromExcelFile("Contacts", 1, 1);
		String lName=eutil.getSingleCellDataFromExcelFile("Contacts", 1, 2);
		String title=eutil.getSingleCellDataFromExcelFile("Contacts", 1, 3);
		CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
		cncp.createNewContacts(fName, lName, title);
		
		
		
	}

}
