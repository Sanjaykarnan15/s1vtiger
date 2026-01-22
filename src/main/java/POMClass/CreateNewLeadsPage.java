package POMClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericeUtility.SeleniumUtility;

public class CreateNewLeadsPage {
	@FindBy(name="firstname")
	private WebElement fristname;
	@FindBy(name="lastname")
	private WebElement lastname;
	@FindBy(xpath="//input[@name='company']")
	private WebElement company;
	@FindBy(name="designation")
	WebElement title;
	@FindBy(name="leadsource")
	private WebElement leadsource;
	@FindBy(name="mobile")
	private WebElement moblienum;
	@FindBy(name="email")
	private WebElement emali;
	@FindBy(name="city")
	
	private WebElement city;
	@FindBy(name="state")
	private WebElement state;
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	public CreateNewLeadsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getfristname() {
		return fristname;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getCompany() {
		return company;
	}
	public WebElement getTitle() {
		return title;
	}
	public WebElement getLeadsource() {
		return leadsource;
	}
	public WebElement getMoblienum() {
		return moblienum;
	}
	public WebElement getEmali() {
		return emali;
	}
	public WebElement getCity() {
		return city;
	}
	public WebElement getState() {
		return state;
	}
	public WebElement getSavebtn() {
		return savebtn;
	}
	
	public void createNewLeadsPage(String fname,String lname,String company) {
		getfristname().sendKeys(fname);
		getLastname().sendKeys(lname);
		getCompany().sendKeys(company);
		getSavebtn().click();
	}
	public void createNewLeadsPage(String lname,String company,String title,String leadsource,String mobilenumber) {
		getLastname().sendKeys(lname);
		getCompany().sendKeys(company);
		getTitle().sendKeys(title);
		getLeadsource().click();
		SeleniumUtility sutil = new SeleniumUtility();
		sutil.selectByValue(getLeadsource(),leadsource);
		getMoblienum().sendKeys(mobilenumber);
		getSavebtn().click();
	}
	public void createNewLeadsPage(String lname,String company,String title,String mobilenumber,String email,String state,String city) 
	{
		getLastname().sendKeys(lname);
		getCompany().sendKeys(company);
		getTitle().sendKeys(title);
		getMoblienum().sendKeys(mobilenumber);
		getEmali().sendKeys(email);
		getState().sendKeys(state);
		getCity().sendKeys(city);
		getSavebtn().click();
		
	}	
	
	
		
}		
	
	
