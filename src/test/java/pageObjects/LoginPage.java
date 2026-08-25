package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement inputEmail;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement inputPassword;
	
	@FindBy(xpath = "//input[@value='Login']")
	WebElement buttonLogin;
	
	public void setEmail(String email) {
		inputEmail.sendKeys(email);
	}
	
	public void setPassword(String password) {
		inputPassword.sendKeys(password);
	}
	
	public void clickLogin() {
		buttonLogin.click();
	}
}
