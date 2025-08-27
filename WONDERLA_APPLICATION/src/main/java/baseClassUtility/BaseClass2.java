package baseClassUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import generic_Utility.PropertiesFileUtility;
import generic_Utility.WebDriverUtility;

public class BaseClass2 {
	
	public WebDriver driver;
	public static WebDriver sDriver;
	PropertiesFileUtility putil=new PropertiesFileUtility();
	WebDriverUtility wutil=new WebDriverUtility();
	
	@BeforeClass
	public void configBC() throws IOException {
		String browser=putil.readDataFromPropertiesFileUtility("Browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		wutil.waitUntilPageLoad(driver);
		String url=putil.readDataFromPropertiesFileUtility("Url");
		driver.get(url);
		Reporter.log("Successfully navigated to URL",true);
		sDriver=driver;
	}
	
	@AfterClass
	public void configAC() {
		driver.quit();
	}
	

}
