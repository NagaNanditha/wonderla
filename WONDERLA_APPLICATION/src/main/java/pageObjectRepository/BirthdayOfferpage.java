package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BirthdayOfferpage {

	WebDriver driver;
	
	public BirthdayOfferpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[text()='Avail this offer']")
	private WebElement availThisOfferBtn;

	public WebElement getAvailThisOfferBtn() {
		return availThisOfferBtn;
	}
	
	
}
