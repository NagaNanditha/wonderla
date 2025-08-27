package generic_Utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	
	//implicit wait
	public void waitUntilPageLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(90));
	}
	
	//explicit waits
	public void waitUntilElementToBeClickable(WebElement ele,WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(90));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void waitUntilElementToBeVisible(WebElement ele,WebDriver driver) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.visibilityOf(ele));
		
	}
	
	//mouse actions
	public void moveToElement(WebDriver driver,WebElement ele){
		Actions action=new Actions(driver);
		action.moveToElement(ele).click().perform();
	}
	
	public void moveToElement(WebElement ele,WebDriver driver){
		Actions action=new Actions(driver);
		action.moveToElement(ele).perform();
	}
	
	//scroll window
	public void scrollTo(WebDriver driver) {
		JavascriptExecutor javascriptexecutor=(JavascriptExecutor) driver;
	    javascriptexecutor.executeScript("window.scrollTo(0,500)");
	}
	
	//switch to child window
	public void switchToChildWindow(WebDriver driver,String parentWindow,Set<String> setOfWindows) {   //setOfWindow->set of child windows
		
		setOfWindows.remove(parentWindow);
		
		for(String window:setOfWindows) {
			
			driver.switchTo().window(window);
		}
	 }
	

}
