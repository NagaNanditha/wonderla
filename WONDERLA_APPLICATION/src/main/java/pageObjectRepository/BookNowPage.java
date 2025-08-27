package pageObjectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookNowPage {
	
   WebDriver driver;
   public BookNowPage(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
   }
   
   @FindBy(xpath = "//span[text()='Check Availability']")
   private WebElement checkAvailablilityBtn;
   
   @FindBy(xpath = "//span[@class=\"toggle-switch\"]")
   private WebElement dayUseToggle;
   
   @FindBy(id = "select-rate-btn")
   private WebElement bookNowBtn;
   
   @FindBy(id = "name")
   private WebElement fullnameTextField;
   
   @FindBy(id = "email")
   private WebElement emailInTextField;
   
   @FindBy(name = "phone")
   private WebElement phonenoTextField;
   
   @FindBy(name = "specialRequest")
   private WebElement specialRequestTextArea;
   
	public WebElement getCheckAvailablilityBtn() {
		return checkAvailablilityBtn;
	}
	
	public WebElement getDayUseToggle() {
		return dayUseToggle;
	}
	
	public WebElement getBookNowBtn() {
		return bookNowBtn;
	}
	
	public WebElement getFullnameTextField() {
		return fullnameTextField;
	}
	
	public WebElement getEmailInTextField() {
		return emailInTextField;
	}
	
	public WebElement getPhonenoTextField() {
		return phonenoTextField;
	}
	
	public WebElement getSpecialRequestTextArea() {
		return specialRequestTextArea;
	}
	   
   
   
   

}
