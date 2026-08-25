package pageObjects;


import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement inputFirstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement inputLastName;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement inputEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement inputTelephone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement inputPassword;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement inputConfirmPassword;

	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='newsletter']")
	WebElement radioButtonNewsletterYes;

	@FindBy(xpath = "//label[normalize-space()='No']//input[@name='newsletter']")
	WebElement radioButtonNewsletterNo;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement checkBoxPrivacyPolicy;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement buttonContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!'] ")
	WebElement confirmMessage;

	public void setFirstName(String firstName) {
		inputFirstName.sendKeys(firstName);
	}

	public void setLastName(String lastName) {
		inputLastName.sendKeys(lastName);
	}

	public void setEmail(String email) {
		inputEmail.sendKeys(email);
	}

	public void setTelephone(String telephone) {
		inputTelephone.sendKeys(telephone);
	}

	public void setPassword(String password) {
		inputPassword.sendKeys(password);
	}

	public void setConfirmPassword(String confirmPassword) {
		inputConfirmPassword.sendKeys(confirmPassword);
	}

	public void clickYesNewsLetter() {
		radioButtonNewsletterYes.click();
	}

	public void clickNoNewsLetter() {
		radioButtonNewsletterNo.click();
	}

	public void clickPrivacyPolicy() {
		checkBoxPrivacyPolicy.click();
	}

	public void clickContinueButton() {
		buttonContinue.click();
		
//		Actions action = new Actions(driver);
//		action.moveToElement(buttonContinue).build().perform();
		
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("arguments[0].click();", buttonContinue);
		
//		buttonContinue.sendKeys(Keys.RETURN);
		
//		WebDriverWait wbWait = new WebDriverWait(driver, Duration.ofSeconds(20));
//		wbWait.until(ExpectedConditions.elementToBeClickable(buttonContinue));
		
		
	}

	public String getConfirmationMessage() {
		try {
			return confirmMessage.getText();
		} catch (Exception e) {
			return e.getMessage();
		}

	}
}
