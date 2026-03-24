package pacakage1.MavenAmazonProject;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Reporter;

import utility.BaseClass;
import utility.ListenersLogic;
import utility.RetryLogic;
@Listeners(ListenersLogic.class)
public class TC1_LoginToAmazon extends BaseClass {

	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentials()
	{
		Reporter.log("Browser and URL launched sucessfully");
			HomePage homepage = new HomePage(driver);
			homepage.hoverOverOnAccountandList(driver);
			homepage.signinClick();
			Reporter.log("Hoverover on account and List and Click on sigin is successful");
			
			LoginPage loginpage = new LoginPage(driver);
			loginpage.enterUsername();
			loginpage.continueClick();
			loginpage.enterPassword();
			loginpage.signinClick();
			 Reporter.log("UserName and Password has been entered successfully");
			//Assersion is added in TestCase file always
			
			SoftAssert s1 = new SoftAssert();
			s1.assertEquals(driver.getTitle(), "Online Shopping site in India: Shop Online for Mobiles, Books, Watches, Shoes and More - Amazon.in", "Assersion Failed if no title");
			s1.assertAll();
			Reporter.log("TC1 pass and assertion is also pass");
	}
	
}
