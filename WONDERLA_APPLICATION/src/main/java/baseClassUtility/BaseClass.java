package baseClassUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import generic_Utility.PropertiesFileUtility;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.HomePage;
import pageObjectRepository.LoginPage;
import pageObjectRepository.MyAccountPage;
import pageObjectRepository.ParkBookingPage;

public class BaseClass {
	
	public WebDriver driver;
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
	}
	
	@BeforeMethod
	public void configBM() throws IOException {
		//login
		HomePage homepage=new HomePage(driver);
		homepage.getLoginBtn().click();
		LoginPage loginpage=new LoginPage(driver);
		String phone_no=putil.readDataFromPropertiesFileUtility("Phone_no");
		loginpage.getMobileNoTextField().sendKeys(phone_no);
		loginpage.getGetotpBtn().click();
		
		WebElement verifyOtpBtn=loginpage.getVerifyOtpBtn();
		wutil.waitUntilElementToBeClickable(verifyOtpBtn, driver);
		verifyOtpBtn.click();
	}
	
	@AfterMethod
	public void config() {
		MyAccountPage myAccountPage=new MyAccountPage(driver);
		HomePage homepage=new HomePage(driver);
		homepage.getMyAccountBtn().click();
		myAccountPage.getLogout().click();
		
	}
	
	@AfterClass
	public void configAC() {
		driver.quit();
	}
	
	

}
