package w3care_Technologies.wonderla_application.booktickets;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import generic_Utility.ExcelFileUtility;
import generic_Utility.PropertiesFileUtility;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.HomePage;
import pageObjectRepository.MyAccountPage;
import pageObjectRepository.ParkBookingPage;

public class BookingTicketAsUserTest extends BaseClass {
	
	@Test
	public void bookingTicketAsAUserTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		ExcelFileUtility eutil=new ExcelFileUtility();
		PropertiesFileUtility putil=new PropertiesFileUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		Thread.sleep(3000);
		//clicking my book tickets button
		HomePage homepage=new HomePage(driver);
	    WebElement bookTicketsBtn = homepage.getBookticketsBtn();
	    wutil.moveToElement(driver, bookTicketsBtn);
	    		

	

		//park-booking page will be displayed
		//click on hyderabad city image
//	    Thread.sleep(3000);
		ParkBookingPage parkbooking=new ParkBookingPage(driver);
		WebElement hyderabadImg = parkbooking.getHyderabadBtn();
		wutil.waitUntilElementToBeVisible(hyderabadImg, driver);
		hyderabadImg.click();
		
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
		
		parkbooking.getProceedBtn().click();
		
		//selecting a ticket from regular ticket section
		parkbooking.getRegularTicket().click();
		parkbooking.getAdultAdd().click();
		
		//click on proceed btn
		parkbooking.getConfirmBtn().click();
		
		//click on skip btn
		WebElement skipBtn=parkbooking.getSkipBtn();
		wutil.moveToElement(driver, skipBtn);
		
		//read data from excel sheet and fill payment form
		String full_name=eutil.readDataFromExcelFileInString("payment_details", 1, 1); 
		String email_id=eutil.readDataFromExcelFileInString("payment_details", 1, 2);
		double pincode=eutil.readDataFromExcelFileInNumber("payment_details", 1, 3);
		parkbooking.getFullnameTF().sendKeys(full_name);
		parkbooking.getEmailIdTF().sendKeys(email_id);
		parkbooking.getPinCodeTF().sendKeys(pincode+"");
		
		parkbooking.getPayTMRadioBtn().click();
		parkbooking.getCheckbox().click();
		parkbooking.getWonderlaiconInParkBookingPage().click();		
		Thread.sleep(4000);
		
		
		
	}
	
	

}
