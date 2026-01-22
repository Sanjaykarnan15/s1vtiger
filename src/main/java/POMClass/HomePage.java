package POMClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericeUtility.SeleniumUtility;

public class HomePage {
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadMenu;
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement contactsMenu;
	@FindBy(xpath="//img[@src=\"themes/softed/images/user.PNG\"]")
	private WebElement accountsIcon;
	@FindBy(linkText="Sign Out")
	private WebElement signoptions;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadMenu() {
		return leadMenu;
	}

	public WebElement getContactsMenu() {
		return contactsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignoptions() {
		return signoptions;
	}
	public void clickLeadmenu() {
		getLeadMenu().click();
	}
	public void clickonContactMenu() {
		getContactsMenu().click();
	}
	public void signOutoption(WebDriver driver) {
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.mouseHoveringActions(driver, getAccountsIcon());
		getSignoptions().click();
	}
	
	
	

}
