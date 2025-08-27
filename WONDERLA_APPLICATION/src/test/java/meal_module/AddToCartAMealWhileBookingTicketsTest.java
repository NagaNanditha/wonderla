package meal_module;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass2;
import generic_Utility.WebDriverUtility;
import pageObjectRepository.HomePage;
import pageObjectRepository.ParkBookingPage;

public class AddToCartAMealWhileBookingTicketsTest extends BaseClass2{
	
	@Test
	public void addToCartAMeal() throws InterruptedException {
		
		WebDriverUtility wutil=new WebDriverUtility();

		//clicking on book tickets button
		Thread.sleep(4000);
		HomePage homepage=new HomePage(driver);
	    homepage.getBookticketsBtn().click();
	 
	   
	    
		//clicking on kochi image button
	    wutil.waitUntilPageLoad(driver);
		ParkBookingPage parkbooking=new ParkBookingPage(driver);
		WebElement kochi=parkbooking.getKochiBtn();
		wutil.waitUntilElementToBeVisible(kochi, driver);
		kochi.click();
		
		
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
		
	    //clicking on proceed btn
		parkbooking.getProceedBtn().click();
		
		//selecting a ticket from regular ticket section
		parkbooking.getRegularTicket().click();
		parkbooking.getAdultAdd().click();
	    
		
		//click on proceed btn
		parkbooking.getConfirmBtn().click();
		
		//click on addtocartBtn by scrolling the section
		WebElement mealbtn = parkbooking.getAddToCartBtnOfBuffetLunchAdultMeal();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", mealbtn);
		mealbtn.click();
		
	
		
		//click on proceed btn
		parkbooking.getProceedBtnForMealsSection().click();
		
		//checking if the meal is added to cart
		WebElement addedMealToCart = parkbooking.getReviewYourBookingList();
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addedMealToCart);
		Thread.sleep(3000);

		
	}

}
