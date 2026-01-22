package genericeUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

public class SeleniumUtility {
	/**
	 * this is a utility methid which has functionlity from selenium llibary 
	 */
public void maximizeWindow(WebDriver driver) {
	driver.manage().window().maximize();
} 
/**
 * this is a generic method to acces the web application in the browser
 * @param driver
 */
public void accesApplication(WebDriver driver,String url) {
	driver.get(url);
}
/**
 * this is the generic method to provide implict wait
 * @param driver
 * @param maxtime
 */
	public void implicityWait(WebDriver driver,int maxtime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxtime));
	}
	/////*** dropdown***//////
	/**
	 * this method is used to select dropdown by SelectByvalue 
	 * @param element
	 * @param value
	 */

	public void selectByValue(WebElement element,String value) {
		Select s = new Select(element);
		s.selectByValue(value);
		
	}
	
	///////////********* Mouse Actions****//////
	/**
	 * this is generic method to perform mouse hovering action
	 * @param driver
	 * @param element
	 */
	public void rightClickActions(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	/**
	 * this is a generic method to perform mouse right click action 
	 * @param driver
	 * @param element
	 */
	public void mouseHoveringActions(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	/////////////////***alert***//////////
	/**
	 * this method is used to perform accpet the alert operation
	 * @param driver
	 */
	public void accpetAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	/**
	 * this method is used to cancel the alert operation
	 * @param driver
	 */
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	//////////*****swithframe*****/////
	/**
	 * this method is used to switch the frame using frame index
	 * @param driver
	 * @param frameIndex
	 */
	public void swithToFrameUseingIndex(WebDriver driver,int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}
	/**
	 * this is generic method to switch to frame using frame name or id attribute 
	 * @param driver
	 * @param nameOrId
	 */
	public void switchToFrameUsingNameOrId(WebDriver driver,String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	/**
	 * this is generic method to switch to frame using frame name 
	 * @param driver
	 * @param element
	 */
	public void switchToframeUseingElement(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
	}
	//////////////////*********** ScreenShot of Web Page *****////
	/**
	 * this is a generic method to capture the screenshot of the web page
	 * @param driver
	 * @return
	 * @param screenshotName
	 * @return
	 * @throws IOException
	 */
	
	public String takepageScreenShot(WebDriver driver,String screenshotName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("\\Screenshot\\"+screenshotName+".png");
		Files.copy(src,dest);
		return dest.getAbsolutePath();
	}
}
