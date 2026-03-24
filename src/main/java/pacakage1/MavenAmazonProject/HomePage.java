package pacakage1.MavenAmazonProject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class='nav-line-2 ']")
	private WebElement accountAndList;
	
	@FindBy(xpath="//a[@class='nav-action-signin-button']")
	private WebElement signIn;
	
	@FindBy(id="twotabsearchtextbox")
	private WebElement SearchField;
	
	@FindBy(id="nav-item-signout")
	private WebElement signOut;
	
	public void hoverOverOnAccountandList(WebDriver driver)
    {
            Actions a1=new Actions(driver);
            a1.moveToElement(accountAndList).perform();
    }
    public void signinClick()
    {
            signIn.click();
    }
    public void SearchProduct() {
		SearchField.sendKeys("Laptop"+Keys.ENTER);
	}
    public void signOutClick()
    {
    	signOut.click();
    }
	
	
}
