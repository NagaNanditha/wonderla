package pageObjectRepository;

import java.awt.print.PageFormat;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name = "mobile")
	private WebElement mobileNoTextField;
	
	@FindBy(xpath = "//input[@name='mobile']/../../../../..//button[text()='Get OTP']")
	private WebElement getotpBtn;
	
	@FindBy(xpath = "//button[text()='Verify OTP & Register']")
	private WebElement verifyOtpBtn;
	
	public WebElement getMobileNoTextField() {
		return mobileNoTextField;
	}

	public WebElement getGetotpBtn() {
		return getotpBtn;
	}

	public WebElement getVerifyOtpBtn() {
		return verifyOtpBtn;
	}
	
	
	
	

	
	

}
