package testCaseRepo;

import org.testng.annotations.Test;

import POMClass.CreateNewLeadsPage;
import POMClass.HomePage;
import POMClass.LeadsPage;
import genericeUtility.BaseClass;
import genericeUtility.ExcelUtility;

public class TC_002 extends BaseClass {
	@Test(groups = {"regression","sanity"})
	public void LE_002() throws Exception {
		HomePage hp=new HomePage(driver);
		hp.clickLeadmenu();
		LeadsPage lp= new LeadsPage(driver);
		lp.clickOnIcon();
		ExcelUtility eUtil=new ExcelUtility();
		String lName=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 1);
		String company=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 2);
		String title=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 3);
		String leadSource=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 4);
		String mobile=eUtil.getSingleCellDataFromExcelFile("Leads", 4, 5);
        CreateNewLeadsPage clp =new CreateNewLeadsPage(driver);
        clp.createNewLeadsPage(lName, company, title, leadSource, mobile);
        System.out.println("Hello");
		
		
		
		
	}

}


