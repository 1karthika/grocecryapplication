package page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.Waitutility;

public class Loginspage {
	Waitutility wait=new Waitutility();
	
	
		public WebDriver driver;
	public	Loginspage(WebDriver driver) {
		
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(name="username") WebElement username;
	@FindBy(name="password") WebElement password;
	@FindBy(xpath = "//button[text()='Sign In']") WebElement login;
	@FindBy(xpath="//b[text()= '7rmart supermarket']") WebElement text;
	@FindBy(xpath="//p[text()= 'Admin Users']") WebElement check;
	
	
	
	public Loginspage verifyValidUsernameonUsernamefield(String usernamevalue)
	{
		username.sendKeys(usernamevalue);
		return this;
	}
	public Loginspage verifyValidPasswordonPasswordfield(String passwordvalue)
	{
		password.sendKeys(passwordvalue);
		return this;
	}
	public HomePage clickLoginButton()
	{
		wait.waitUntilElementToBeClickable(driver, login);//by wait utility
		login.click();
		return new HomePage(driver);
	}
	public boolean isDashboardDisplayed() {
		return check.isDisplayed();
	}
	public String istitledisplayed()  {
		return text.getText();
		
	}
	}


	






