package POMClass;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	@FindBy(xpath="//input[@type='text']")
	private WebElement search;


	public WebElement getSearch() {
		return search;
	}
	public Home(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void searchbox(WebDriver driver) {
		getSearch().sendKeys("iphone",Keys.ENTER);
		
	}
}
