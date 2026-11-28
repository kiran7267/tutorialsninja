package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups={"regression","master"})
	public void verify_account_registration() throws InterruptedException {
		
		logger.info("***** Starting TC001_AccountRegistrationTest *****");
		
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account Link");
		
		hp.clickRegister();
		logger.info("Clicked on Register Link");

		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("Providing customer details...");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLasttName(randomString().toUpperCase());
		regpage.setEmail(randomString() + "@gmail.com");
		regpage.SetTelephone(randomNumber().toUpperCase());

		String password = randomAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);

		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		Thread.sleep(3000);
		
		logger.info("Validating expected message...");
		String confmsg = regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			//logger.error("Test failed...");
			//logger.debug("Debug logs...");
			Assert.fail();
		}
	}

}
