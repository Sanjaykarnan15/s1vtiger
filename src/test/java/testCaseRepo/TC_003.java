package testCaseRepo;

import org.testng.annotations.Test;

import POMClass.CreateNewLeadsPage;
import POMClass.HomePage;
import POMClass.LeadsPage;
import genericeUtility.BaseClass;

public class TC_003 extends BaseClass {
	@Test(groups = {"smoke","regression"})
	public void LE_003() throws Exception{
		HomePage hp = new HomePage(driver);
		hp.clickLeadmenu();
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnIcon();
		String lname=eutil.getSingleCellDataFromExcelFile("Leads", 7, 1);
		String company=eutil.getSingleCellDataFromExcelFile("Leads", 7, 2);
		String title=eutil.getSingleCellDataFromExcelFile("leads",7, 3);
		String mobile=eutil.getSingleCellDataFromExcelFile("Leads", 7, 3);
		 String email=eutil.getSingleCellDataFromExcelFile("Leads", 7, 5);
			String city=eutil.getSingleCellDataFromExcelFile("Leads", 7, 6);
			String state=eutil.getSingleCellDataFromExcelFile("Leads", 7, 7);
			CreateNewLeadsPage clp=new CreateNewLeadsPage(driver);
			clp.createNewLeadsPage(lname, company, title, mobile, email, city, state);


	}
	
}
