package w3care_Technologies.wonderla_application.booktickets;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass2;
import generic_Utility.ExcelFileUtility;
import generic_Utility.PropertiesFileUtility;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.HomePage;
import pageObjectRepository.ParkBookingPage;

public class BookingMultipleTicketsInDiffrentPackagesAsGuestTest extends BaseClass2 {
	
	@Test
	public void guestBookingTicketsInMultiplePackagesTest() throws InterruptedException  {
	
    WebDriverUtility wutil=new WebDriverUtility();
       
	//clicking on booktickets button
	Thread.sleep(3000);
	HomePage homepage=new HomePage(driver);
	homepage.getBookticketsBtn().click();

	//clicking on hyderabad image button
	ParkBookingPage parkbooking=new ParkBookingPage(driver);
	parkbooking.getHyderabadBtn().click();
	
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
		
	//click on proceed button
	parkbooking.getProceedBtn().click();
	
	//selecting a ticket from regular ticket section
	parkbooking.getRegularTicket().click();
	parkbooking.getAdultAdd().click();
	
	//selecting a ticket from fastract ticket section
	parkbooking.getFastractDropDown().click();
	parkbooking.getFastractAddBtn().click();
	
	//click on proceed btn
	parkbooking.getConfirmBtn().click();
		
	
	//click on skip btn
	WebElement skipBtn=parkbooking.getSkipBtn();
	wutil.moveToElement(driver, skipBtn);
	
	
	
	}
	

}
