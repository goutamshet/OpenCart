package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups = {"Regression","Master"})
	public void verifyAccountRegistration() {
		
		try {
		logger.info("***** Starting TC001_AccountRegistrationTest *****");
		HomePage homePage = new HomePage(driver);
		//click on My Account
		homePage.clickMyAccount();
		logger.info("Clicked on My Account Link");
		// click on register
		homePage.clickRegister();
		logger.info("Clicked on Register Link");

		
		AccountRegistrationPage registrationPage = new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details");

		registrationPage.setFirstName(randomString().toUpperCase());
		registrationPage.setLastName(randomString().toUpperCase());
		// registrationPage.setEmail("johndavid@gmail.com");
		
		// Generate random email id
		registrationPage.setEmail(randomString()+"@gmail.com");
		
		//registrationPage.setTelephone("9999484848");
		registrationPage.setTelephone(randomNumbers());
		
		//registrationPage.setPassword("john@1234");
		//registrationPage.setConfirmPassword("john@1234");
		
		String password = randomAlphanumeric();
		
		registrationPage.setPassword(password);
		registrationPage.setConfirmPassword(password);
		
		registrationPage.clickPrivacyPolicy();
		registrationPage.clickContinueButton();
		
		logger.info("Validating expected message");

		String confirmationMessage = registrationPage.getConfirmationMessage();
		Assert.assertEquals(confirmationMessage, "Your Account Has Been Created!");
		}
		catch(Exception e){
			// Relevant log levels should be mentioned
			logger.error("Test Failed"); 
			logger.debug("Debug Logs"); // detailed logs
			Assert.fail();

		}
		logger.info("*****Completed*****");
	}
	
	
	
	
}
