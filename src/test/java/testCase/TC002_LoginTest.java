package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups = {"Sanity","Master"})
	public void verifyLogin() {
		
		try {
		logger.info("***** Starting TC002_LoginTest ***** ");
		
		// Home Page
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();
		
		// Login Page
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setEmail(p.getProperty("email"));
		loginPage.setPassword(p.getProperty("password"));
		loginPage.clickLogin();
		
		// My Account Page
		MyAccountPage myAccountPage = new MyAccountPage(driver);
		boolean targetPage = myAccountPage.isMyAccountPageExists();
		
		Assert.assertEquals(targetPage, true , "Login Failed");
		
		logger.info("***** Completed TC002_LoginTest ***** ");
		}
		catch (Exception e) {
			// TODO: handle exception
			Assert.fail();
		}
	}
}
