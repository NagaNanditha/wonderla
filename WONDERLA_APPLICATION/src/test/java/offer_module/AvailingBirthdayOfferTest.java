package offer_module;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass2;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.BirthdayOfferpage;
import pageObjectRepository.HomePage;
import pageObjectRepository.OffersPage;
import pageObjectRepository.ParkBookingPage;

public class AvailingBirthdayOfferTest extends BaseClass2{

	@Test
	public void availingBirthdayOfferTest() throws InterruptedException {
		
	WebDriverUtility webdriverutility=new WebDriverUtility();
	
	//clicking offers button
	HomePage homepage=new HomePage(driver);
	homepage.getOfferBtn().click();
	
//	webdriverutility.scrollTo(driver);
	
	//searching for birthday offer
	OffersPage offerpage=new OffersPage(driver);
	WebElement birthdayOfferLink = offerpage.getBirthdayOfferLink();
	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", birthdayOfferLink);
	
	//click on view details btn
	offerpage.getViewDetailsButton().click();
	Thread.sleep(4000);
	//if birthday offer is correct than click on avail now button
	BirthdayOfferpage bdayOfferPage=new BirthdayOfferpage(driver);
	
	String currentUrl=driver.getCurrentUrl();
	
	if(currentUrl.contains("birthday-offer")) {
		
		bdayOfferPage.getAvailThisOfferBtn().click();
	}else {
		Reporter.log("this is not birthday offer");
	}
	
	
	
	//switching to child window
	String parentWindowId=driver.getWindowHandle();
	Set<String> childWindowIds = driver.getWindowHandles();
	webdriverutility.switchToChildWindow(driver, parentWindowId, childWindowIds);
	
	//clicking on bhubaneswar img
	ParkBookingPage parkbooking=new ParkBookingPage(driver);
	parkbooking.getBhubaneswarBtn().click();
	
	//clicking on particular date and clicking on proceedBtn
			//October-10-09
			for(;;){	

				try {
				parkbooking.getDate().click();
				break;
				
				}catch(Exception e) {
					 parkbooking.getCalenderNextBtn().click();
				}
			}
			
//	driver.findElement(By.xpath("(//h2[text()='August 2025']/../../..//div[text()='27'])[2]")).click();
	
			//clicking on proceed btn
			parkbooking.getProceedBtn().click();
			
			//select the adult tickect enable birthday option to become 1
			parkbooking.getOfferTickets().click();
			parkbooking.getAddBtnForAdultTicket().click();
			

			
			//close the slide 
			Thread.sleep(2000);
		    driver.findElement(By.xpath("//button[@class=\"flex items-center justify-center absolute right-5 top-2.5 size-8 rounded-full border-[1.56px] border-[#dedede] md:top-8\"]")).click();
			
			//click on confirm btn
			parkbooking.getConfirmBtn().click();
			
			//click on skip btn
			WebElement skipBtn=parkbooking.getSkipBtn();
			webdriverutility.moveToElement(driver, skipBtn);
		
			//viewing the booking list
			WebElement bookingList=parkbooking.getReviewYourBookingList2();
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bookingList);
			Thread.sleep(4000);
	
	}
	

}
