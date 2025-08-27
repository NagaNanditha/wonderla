package date_module;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass2;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.HomePage;
import pageObjectRepository.ParkBookingPage;

@Listeners(listnersUtility.ListinersImplementationClass.class)
public class ClickingOnProceedButtonWithoutChoosingDateTest extends BaseClass2{

	@Test
	public void clickingOnProceedButtonWithoutChoosingDateTest() throws InterruptedException {
		WebDriverUtility wutil=new WebDriverUtility();
		//clicking on booktickets button
		HomePage homepage=new HomePage(driver);
		homepage.getBookticketsBtn().click();

		//clicking on hyderabad image button
		ParkBookingPage parkbooking=new ParkBookingPage(driver);
		WebElement  hydImg=parkbooking.getHyderabadBtn();

		wutil.moveToElement(driver, hydImg);
		
		parkbooking.getProceedBtn().click();
		//selecting a ticket
		parkbooking.getRegularTicket().click();
		String expectedValue="";
		String actualValue=parkbooking.getPleaseEnterVisitDatePopUp().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Thread.sleep(3000);
		
	}
}
