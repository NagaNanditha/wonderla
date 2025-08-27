package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
	
	WebDriver driver;
	
	public MyAccountPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h4[text()='My Bookings']")
	private WebElement myBookingsBtn;
	
	@FindBy(xpath = "//h6[text()='Book tickets ']")
	private WebElement bookticketsBtn;
	
	
	@FindBy(xpath = "//p[text()='Pending']")
	private WebElement pendingBtn;
	
	@FindBy(xpath = "//p[text()='Pending']")
	private WebElement visitorTicketDetailsButton;

	@FindBy(xpath = "//button[text()='Logout']")
	private WebElement logout;
	
	@FindBy(name = "fullName")
	private WebElement guestFullNameTF;
	
	@FindBy(name = "email")
	private WebElement guestEmailIdTF;
	
	@FindBy(xpath  = "//div[text()='Select Gender']")
	private WebElement guestGenderDropDown;
	
	
	@FindBy(xpath = "//span[text()='Female']")
	private WebElement guestGender;
	
	@FindBy(name = "dob")
	private WebElement guestDobBtn;
	
	@FindBy(xpath = "//label[text()='PIN Code']")
	private WebElement pincodeTF;
   
	@FindBy(xpath = "//label[text()='Home Address']")
	private WebElement homeAddressTF;
	
	@FindBy(name = "region")
	private WebElement regionTF;
	
	@FindBy(xpath = "//button[text()='Confirm & Update']")
	private WebElement confirmAndUpdateBtn;
	
	
	public WebElement getBookticketsBtn() {
		return bookticketsBtn;
	}

	public WebElement getConfirmAndUpdateBtn() {
		return confirmAndUpdateBtn;
	}

	public WebElement getGuestFullNameTF() {
		return guestFullNameTF;
	}

	public WebElement getGuestEmailIdTF() {
		return guestEmailIdTF;
	}

	public WebElement getGuestGenderDropDown() {
		return guestGenderDropDown;
	}

	public WebElement getGuestGender() {
		return guestGender;
	}

	public WebElement getGuestDobBtn() {
		return guestDobBtn;
	}

	public WebElement getPincodeTF() {
		return pincodeTF;
	}

	public WebElement getHomeAddressTF() {
		return homeAddressTF;
	}

	public WebElement getRegionTF() {
		return regionTF;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getMyBookingsBtn() {
		return myBookingsBtn;
	}

	public WebElement getPendingBtn() {
		return pendingBtn;
	}

	public WebElement getVisitorTicketDetailsButton() {
		return visitorTicketDetailsButton;
	}
	
	
}
