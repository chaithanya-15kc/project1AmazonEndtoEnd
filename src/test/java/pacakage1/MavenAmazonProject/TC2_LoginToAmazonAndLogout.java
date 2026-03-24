package pacakage1.MavenAmazonProject;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC2_LoginToAmazonAndLogout extends BaseClass {

	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentialsLogout() throws InterruptedException
	{
		Reporter.log("Browser and URL launched successfully");
		HomePage homepage = new HomePage(driver);
		homepage.hoverOverOnAccountandList(driver);
		homepage.signinClick();
		Reporter.log("Hoverover on account and List and Click on sigin is successful");
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterUsername();
		loginpage.continueClick();
		Thread.sleep(2000);
		loginpage.enterPassword();
		loginpage.signinClick();
		Thread.sleep(3000);
		Reporter.log("UserName and Password has been entered and login is successful");
		
		homepage.hoverOverOnAccountandList(driver);
		homepage.signOutClick();
		Reporter.log("Hoverover on account and List and Click on signout is successful");
		
	   Assert.assertEquals(driver.getTitle(), "Amazon Sign-In");
	        
	   Reporter.log("Test Case 2 is Pass as Assertion is alos Pass");
	}
}
