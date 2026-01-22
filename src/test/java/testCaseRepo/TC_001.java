package testCaseRepo;
import org.testng.annotations.Test;

import POMClass.CreateNewLeadsPage;
import POMClass.HomePage;
import POMClass.LeadsPage;
import genericeUtility.BaseClass;
import genericeUtility.ExcelUtility;

public class TC_001 extends BaseClass{
	@Test(groups = {"smoke"})
	public void LE_001() throws Exception {
		HomePage hp= new HomePage(driver);
        hp.clickLeadmenu();
        LeadsPage lp= new LeadsPage(driver);
        lp.clickOnIcon();
        CreateNewLeadsPage clp= new CreateNewLeadsPage(driver);
        ExcelUtility eUtil=new ExcelUtility();
        String fname=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 1);
        String lname=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 2);
        String company=eUtil.getSingleCellDataFromExcelFile("Leads", 1, 3);
        clp.createNewLeadsPage(fname, lname, company);
	}
         @Test
         public void hi() {
        	 System.out.println("Happy Pongal");
         }
}
	
	



