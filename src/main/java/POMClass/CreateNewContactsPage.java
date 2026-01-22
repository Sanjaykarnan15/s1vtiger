package POMClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateNewContactsPage {
	@FindBy(name="firstname")
	private WebElement fristname;
	@FindBy(name="lastname")
	private WebElement lastname;
	@FindBy(name="leadsource")
	private WebElement leadsourece;
	@FindBy(name="title")
	private WebElement title;
	@FindBy(name="department")
	private WebElement department;
	@FindBy(name="email")
	private WebElement email;
	@FindBy(name="mobile")
	private WebElement moblie;
	@FindBy(name="mailingcity")
	private WebElement city;
	@FindBy(name="mailingstate")
	private WebElement state;
	@FindBy(name="mailingcountry")
	private WebElement country;
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement savebutton;
	public CreateNewContactsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getFristname() {
		return fristname;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getLeadsourece() {
		return leadsourece;
	}
	public WebElement getTitle() {
		return title;
	}
	public WebElement getDepartment() {
		return department;
	}
	public WebElement getEmail() {
		return email;
	}
	public WebElement getMoblie() {
		return moblie;
	}
	public WebElement getCity() {
		return city;
	}
	public WebElement getState() {
		return state;
	}
	public WebElement getCountry() {
		return country;
	}
	
	public WebElement getSavebutton() {
		return savebutton;
	}
	public void createNewContacts(String fristname,String lastname,String title) {
		getFristname().sendKeys(fristname);
		getLastname().sendKeys(lastname);
		getTitle().sendKeys(title);
		getSavebutton().click();
	}
	public void createNewContacts(String lastname,String department,String email,String moblie) {
		getLastname().sendKeys(lastname);
		getDepartment().sendKeys(department);
		getEmail().sendKeys(email);
		getMoblie().sendKeys(moblie);
		getSavebutton().click();
	}
	public void createNewContacts(String lastname,String department,String email,String city,String state,String country) {
		getLastname().sendKeys(lastname);
		getDepartment().sendKeys(department);
		getEmail().sendKeys(email);
		getCity().sendKeys(city);
		getState().sendKeys(state);
		getCountry().sendKeys(country);
		getSavebutton().click();
	}
	
	

}
