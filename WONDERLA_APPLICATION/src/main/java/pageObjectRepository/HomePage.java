package pageObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h2[text()='Login']")
	private WebElement loginBtn;
	
	@FindBy(xpath = "//h6[text()='Book tickets ']")
	private WebElement bookticketsBtn;
	
	@FindBy(xpath = "//img[@alt='Desktop Logo']/../../../..//span[text()='Park']")
	private WebElement parkDropDown;
	
	@FindBy(xpath = "//img[@alt=\"Desktop Logo\"]")
	private WebElement wonderlaIcon;
	
	@FindBy(xpath = "//img[@alt='Desktop Logo']/../../..//span[contains(text(),'Offers')]")
	private WebElement offerBtn;
	
	@FindBy(xpath = "//img[@alt='Desktop Logo']/../../..//span[contains(text(),'Rides')]")
	private WebElement ridesBtn;
	
	@FindBy(xpath = "//*[local-name()='svg' and @class='h-2.5 w-4 fill-yellow lg:h-[17px] lg:w-[26px]']")
    private WebElement hamburger;	
	
	@FindBy(xpath = "//span[text()='Kids']")
	private WebElement kidsRidesLink;
	
	@FindBy(xpath = "//span[text()='Kids']/../../../..//div[text()='Explore All Rides!']")
	private WebElement exploreAllRidesBtn;
	
	@FindBy(xpath = "//img[@alt='Hyderabad landmark']")
	private WebElement hydImg;
	
	@FindBy(xpath = "//h2[text()='My Account']")
	private WebElement myAccountBtn;
	
	@FindBy(xpath = "//span[text()='Resorts']")
	private WebElement resortDropDown;
	
	@FindBy(xpath = "(//span[text()='Resort'])[1]")
	private WebElement resortLink;
	
	

	public WebElement getResortDropDown() {
		return resortDropDown;
	}

	public WebElement getResortLink() {
		return resortLink;
	}

	public WebElement getMyAccountBtn() {
		return myAccountBtn;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getBookticketsBtn() {
		return bookticketsBtn;
	}

	public WebElement getParkDropDown() {
		return parkDropDown;
	}

	public WebElement getWonderlaIcon() {
		return wonderlaIcon;
	}

	public WebElement getOfferBtn() {
		return offerBtn;
	}

	public WebElement getRidesBtn() {
		return ridesBtn;
	}

	public WebElement getHamburger() {
		return hamburger;
	}

	public WebElement getKidsRidesLink() {
		return kidsRidesLink;
	}

	public WebElement getExploreAllRidesBtn() {
		return exploreAllRidesBtn;
	}

	public WebElement getHydImg() {
		return hydImg;
	}
	
	
	


}
