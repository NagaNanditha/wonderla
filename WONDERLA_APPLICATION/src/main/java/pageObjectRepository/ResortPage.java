package pageObjectRepository;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResortPage {

	WebDriver driver;
	
	public ResortPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//span[text()='CHECK-IN DATE']")
	private WebElement checkInDate;
	
	@FindBy(xpath = "//span[text()='CHECK-OUT DATE']")
	private WebElement checkOutDate;
	
	@FindBy(xpath = "//span[contains(text(),'1 Room - ')]")
	private WebElement guestsLink;
	
	@FindBy(xpath = "//button[text()='+']")
	private WebElement incrementGuestCount;
	
	@FindBy(xpath = "//span[text()='Aug']")
	private WebElement monthDropDown;
	
	@FindBy(xpath = "//span[text()='Aug']/../../../..//button[text()='Oct']")
	private WebElement octMonth;
	
	@FindBy(xpath = "//button[text()='1']")
	private WebElement octDateForCheckIn;
	
	@FindBy(xpath = "//button[text()='1']")
	private WebElement octDateForCheckOut;
	
	@FindBy(xpath = "//button[text()='BOOK NOW']")
	private WebElement bookNowBtn;
	
	

	public WebElement getBookNowBtn() {
		return bookNowBtn;
	}

	public WebElement getMonthDropDown() {
		return monthDropDown;
	}

	public WebElement getOctDateForCheckOut() {
		return octDateForCheckOut;
	}

	public WebElement getOctMonth() {
		return octMonth;
	}

	public WebElement getOctDateForCheckIn() {
		return octDateForCheckIn;
	}

	public WebElement getCheckInDate() {
		return checkInDate;
	}

	public WebElement getCheckOutDate() {
		return checkOutDate;
	}

	public WebElement getGuestsLink() {
		return guestsLink;
	}

	public WebElement getIncrementGuestCount() {
		return incrementGuestCount;
	}
	
	
}
