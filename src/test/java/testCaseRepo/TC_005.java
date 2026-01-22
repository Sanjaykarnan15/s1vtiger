package testCaseRepo;

import org.testng.annotations.Test;

import POMClass.ContactsPage;
import POMClass.CreateNewContactsPage;
import POMClass.HomePage;
import genericeUtility.BaseClass;

public class TC_005 extends BaseClass{
	@Test(groups = "sanity")
	public void CON_002() throws Exception {
		HomePage hp = new HomePage(driver);
		hp.clickonContactMenu();
		ContactsPage cp=new ContactsPage(driver);
		cp.clickOnIcon();
		String lName=eutil.getSingleCellDataFromExcelFile("Contacts", 4, 1);
		String dept=eutil.getSingleCellDataFromExcelFile("Contacts", 4, 2);
		String email=eutil.getSingleCellDataFromExcelFile("Contacts", 4, 3);
		String  mobile=eutil.getSingleCellDataFromExcelFile("Conatcts", 4, 4);
		CreateNewContactsPage cncp=new CreateNewContactsPage(driver);
		cncp.createNewContacts(lName, dept, email, mobile);
	}


}
