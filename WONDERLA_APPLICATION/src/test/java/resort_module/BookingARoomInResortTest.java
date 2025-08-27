package resort_module;

import java.io.IOException;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass2;
import generic_Utility.ExcelFileUtility;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.BookNowPage;
import pageObjectRepository.HomePage;
import pageObjectRepository.ResortPage;

public class BookingARoomInResortTest extends BaseClass2{
	
	@Test
	public void bookingATicketInResort() throws InterruptedException, EncryptedDocumentException, IOException {
		
		WebDriverUtility webdriverutility=new WebDriverUtility();
		
		//move to resorts dropdown
		HomePage homepage=new HomePage(driver);
		WebElement resortDropDown = homepage.getResortDropDown();
		webdriverutility.moveToElement(resortDropDown, driver);
		
		//click on resorts link
	    WebElement	resortLink=homepage.getResortLink();
	    webdriverutility.moveToElement(driver, resortLink);
		
		
		ResortPage resortpage=new ResortPage(driver);
		
	   //choosing date for check In Date
		WebElement checkInDate=resortpage.getCheckInDate();
		webdriverutility.waitUntilElementToBeVisible(checkInDate, driver);
		checkInDate.click();
		
		resortpage.getMonthDropDown().click();
		resortpage.getOctMonth().click();
		resortpage.getOctDateForCheckIn().click();
		
		//choosing date for check Out Date
		resortpage.getOctDateForCheckOut().click();
		
		//choosing no of guests
		resortpage.getGuestsLink().click();
		resortpage.getIncrementGuestCount().click();
		
		//clicking on  booknow btn
		resortpage.getBookNowBtn().click();
		
		//switching to child window
		String parentWindowId=driver.getWindowHandle();
		Set<String> childWindowIds = driver.getWindowHandles();
		webdriverutility.switchToChildWindow(driver, parentWindowId, childWindowIds);
		
		//click on toggle for selecting day use and checking the availability of rooms
		BookNowPage booknowpage=new BookNowPage(driver);
		booknowpage.getDayUseToggle().click();
		Thread.sleep(3000);
		WebElement checkAvailabilityBtn = booknowpage.getCheckAvailablilityBtn();
	    webdriverutility.waitUntilElementToBeVisible(checkAvailabilityBtn, driver);
        checkAvailabilityBtn.click();
		
		
		//clicking on book now btn for available rooms
		booknowpage.getBookNowBtn().click();
		
		//entering all guest details
		ExcelFileUtility eutil=new ExcelFileUtility();
		String fullname=eutil.readDataFromExcelFileInString("payment_details", 1, 1);
		
		String email=eutil.readDataFromExcelFileInString("payment_details", 1,2);
		long phoneno=eutil.readDataFromExcelFileForPhoneNo("payment_details", 1,5);
		String specialrequest=eutil.readDataFromExcelFileInString("payment_details", 1, 4);
		
		booknowpage.getFullnameTextField().sendKeys(fullname);
		booknowpage.getEmailInTextField().sendKeys(email);
		booknowpage.getPhonenoTextField().sendKeys(phoneno+"");
		booknowpage.getSpecialRequestTextArea().sendKeys(specialrequest);
			
		
	}

}
