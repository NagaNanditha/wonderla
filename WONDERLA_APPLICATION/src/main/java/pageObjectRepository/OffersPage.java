package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OffersPage {
	
	WebDriver driver;
	
	public OffersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h3[starts-with(text(),'Birthday Offer')]")
	private WebElement birthdayOfferLink;
	
	@FindBy(xpath = "//h3[starts-with(text(),'Birthday Offer')]/../../..//div[text()='view details']")
	private WebElement viewDetailsButton;  //of birthday offer

	public WebElement getBirthdayOfferLink() {
		return birthdayOfferLink;
	}

	public WebElement getViewDetailsButton() {
		return viewDetailsButton;
	}
	
	
	

}
