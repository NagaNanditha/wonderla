package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ParkBookingPage {

	WebDriver driver;
	
	public ParkBookingPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[@alt='Hyderabad landmark']")
	private WebElement HyderabadBtn;
	
	@FindBy(xpath = "//p[text()='Kochi']")
	private WebElement kochiBtn;
	
	@FindBy(xpath = "//img[@alt=\"Bhubaneswar landmark\"]")
	private WebElement bhubaneswarBtn;
	
	
	@FindBy(xpath = "//h2[text()='October 2025']/../../..//div[text()='9']")
	private WebElement date;
	
	@FindBy(xpath = "//button[text()='Proceed']")   //for location page
	private WebElement proceedBtn;
	
	@FindBy(xpath = "//h4[text()='Regular Ticket']")
	private WebElement regularTicket;
	
	@FindBy(xpath = "//h4[text()='Offer Tickets']")
	private WebElement offerTickets;
	
	@FindBy(xpath = "(//h4[text()='Offer Tickets']/../../../../..//button[text()='ADD'])[1]")   //for offers tickets
	private WebElement addBtnForAdultTicket;
	
	@FindBy(xpath = "(//*[local-name()='svg'  and @class=\"size-[18px] text-black\"])[2]")  //for slide while choosing birthday offer ticket
	private WebElement closeBtnOfBirthdaySlide;
	
	@FindBy(xpath = " //h4[text()='Regular Ticket']/../../../../../..//h3[text()='Adult']/../../../..//button[text()='ADD']") //for regular tickets
	private WebElement adultAdd;
	
	@FindBy(xpath = "//h4[text()='Regular Ticket']/../../../../../..//h3[text()='Senior Citizens']/../../../..//button[text()='ADD']")
	private WebElement seniorCitizensAddBtn;
	
	@FindBy(xpath = " //button[text()='Confirm & Proceed']")  //for ticket page
	private WebElement confirmBtn;

	@FindBy(xpath = "(//p[text()='SKIP'])[2]")
	private WebElement skipBtn;
	
	@FindBy(xpath = "//h3[text()='Buffet Lunch Adult | Snacks']/../../../..//button[text()='more info']")
	private WebElement moreInfoBtnOfBuffetLunchAdultMeal;
	
	@FindBy(xpath = "//h3[text()='Buffet Lunch Adult | Snacks']/../../../..//button[text()='add to cart']")
	private WebElement addToCartBtnOfBuffetLunchAdultMeal;
	
	@FindBy(xpath = "//p[text()='proceed']")
	private WebElement proceedBtnForMealsSection;
	
	@FindBy(xpath =  "//h3[text()='my add-ons']/..//p[text()='(Taxes)']")   //confirming meals
	private WebElement reviewYourBookingList;
	
	@FindBy(xpath = "//h2[text()='ticket summary']/../../..//p[text()='(Taxes) ']") //confirming tickects
	private WebElement reviewYourBookingList2;
	
	@FindBy(name = "fullName")
	private WebElement FullnameTF;
	
	@FindBy(name = "email")
	private WebElement emailIdTF;
	
	@FindBy(name = "pinCode")
	private WebElement pinCodeTF;
	
	@FindBy(xpath = "//img[@alt='Paytm Logo']")
	private WebElement payTMRadioBtn;
	
	@FindBy(xpath = "(//input[@type=\"checkbox\"])[2]")
	private WebElement checkbox;
	
	@FindBy(xpath = "//button[text()='Proceed to pay']")
	private WebElement proceedToPayBtn;
	
	@FindBy(xpath = "//img[@alt=\"logo\"]")
	private WebElement wonderlaiconInParkBookingPage;

	@FindBy(xpath = "(//*[local-name()='svg' and @class=\"h-5 w-3\"])[2]")
	private WebElement calenderNextBtn;
	
	@FindBy(xpath = "//h4[text()='FastTrack']")
	private WebElement fastractDropDown;
	
	@FindBy(xpath = "//h4[text()='FastTrack']/../../../../..//h3[text()='Fastrack Adult']/../../..//button[text()='ADD']")
	private WebElement fastractAddBtn;
	
	@FindBy(xpath = "//div[@class=\"relative z-10 max-h-[90dvh] w-full max-w-2xl overflow-y-auto p-6 shadow-xl ml-4 mr-4 flex flex-col rounded-[40px] bg-white md:w-[350px]\"]")
	private WebElement pleaseEnterVisitDatePopUp;
	
	
	

	public WebElement getPleaseEnterVisitDatePopUp() {
		return pleaseEnterVisitDatePopUp;
	}

	public WebElement getReviewYourBookingList2() {
		return reviewYourBookingList2;
	}

	public WebElement getCloseBtnOfBirthdaySlide() {
		return closeBtnOfBirthdaySlide;
	}

	public WebElement getAddBtnForAdultTicket() {
		return addBtnForAdultTicket;
	}

	public WebElement getOfferTickets() {
		return offerTickets;
	}

	public WebElement getBhubaneswarBtn() {
		return bhubaneswarBtn;
	}

	public WebElement getReviewYourBookingList() {
		return reviewYourBookingList;
	}

	public WebElement getProceedBtnForMealsSection() {
		return proceedBtnForMealsSection;
	}

	public WebElement getKochiBtn() {
		return kochiBtn;
	}

	public WebElement getSeniorCitizensAddBtn() {
		return seniorCitizensAddBtn;
	}

	public WebElement getFastractDropDown() {
		return fastractDropDown;
	}

	public WebElement getFastractAddBtn() {
		return fastractAddBtn;
	}

	public WebElement getWonderlaiconInParkBookingPage() {
		return wonderlaiconInParkBookingPage;
	}

	public WebElement getCalenderNextBtn() {
		return calenderNextBtn;
	}

	public WebElement getHyderabadBtn() {
		return HyderabadBtn;
	}

	public WebElement getDate() {
		return date;
	}

	public WebElement getProceedBtn() {
		return proceedBtn;
	}

	public WebElement getRegularTicket() {
		return regularTicket;
	}

	public WebElement getAdultAdd() {
		return adultAdd;
	}

	public WebElement getConfirmBtn() {
		return confirmBtn;
	}

	public WebElement getSkipBtn() {
		return skipBtn;
	}

	public WebElement getMoreInfoBtnOfBuffetLunchAdultMeal() {
		return moreInfoBtnOfBuffetLunchAdultMeal;
	}

	public WebElement getAddToCartBtnOfBuffetLunchAdultMeal() {
		return addToCartBtnOfBuffetLunchAdultMeal;
	}

	public WebElement getFullnameTF() {
		return FullnameTF;
	}

	public WebElement getEmailIdTF() {
		return emailIdTF;
	}

	public WebElement getPinCodeTF() {
		return pinCodeTF;
	}

	public WebElement getPayTMRadioBtn() {
		return payTMRadioBtn;
	}

	public WebElement getCheckbox() {
		return checkbox;
	}

	public WebElement getProceedToPayBtn() {
		return proceedToPayBtn;
	}
	
	
}
