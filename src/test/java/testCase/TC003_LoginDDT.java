package testCase;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

	// data provider class should be mentioned if outside package
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups = "Data Driven")
	public void verifyLoginDDT(String email, String password, String expectedResult) {

		try {
		logger.info("****** Started TC003_LoginDDT ******* ");
		// Home Page
		HomePage homePage = new HomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();
		

		// Login Page
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setEmail(email);
		loginPage.setPassword(password);
		loginPage.clickLogin();

		// My Account Page
		MyAccountPage myAccountPage = new MyAccountPage(driver);
		boolean targetPage = myAccountPage.isMyAccountPageExists();

		// Data valid and login success -> test pass 
		//				  login failed -> test fail
		if (expectedResult.equalsIgnoreCase("Valid")) {
			if (targetPage == true) {
				myAccountPage.clickLogout();
				Assert.assertTrue(true);

			} else {
				Assert.assertTrue(false);
			}
		}
		// Data Invalid and login success -> test fail 
		//				    login failed -> test pass
		if (expectedResult.equals("Invalid")) {
			if (targetPage == true) {
				myAccountPage.clickLogout();
				Assert.assertTrue(false);
			}else {
				Assert.assertTrue(true);
			}
		}
		}catch (Exception e) {
			// TODO: handle exception
			Assert.fail();
		}
		logger.info("****** Completed TC003_LoginDDT ******* ");
	}

}
