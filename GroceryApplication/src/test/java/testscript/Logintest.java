package testscript;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import automationgrocery.*;
import constant.Constants;
import page.HomePage;
import page.Loginspage;

import utilities.ExcelUtility;
;

	

	public class Logintest extends TestNgbase 
	{
		HomePage home;
		
		@Test(priority=1,description="user is trying to login with valid credentials",groups= {"smoke"})
		public void verifyUserwithValidCredentials() throws IOException
		{
			String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
			String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
			
			Loginspage loginpage = new Loginspage(driver);
			loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
			home=loginpage.clickLoginButton();
			boolean display= loginpage.isDashboardDisplayed();
			Assert.assertTrue(display,Constants.validcredentialerror);
			
		}
		@Test(priority=2,description="user is trying to login with invalid username and valid password",retryAnalyzer = retry.Retry.class )
		public void verifyInvalidusernameandValidPassword() throws IOException {
			String usernamevalue = ExcelUtility.readStringData(1 ,0, "loginpages");
			String passwordvalue = ExcelUtility.readStringData(1, 1, "loginpages");
			
			Loginspage loginpage = new Loginspage(driver);
			loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue).clickLoginButton();
			String expected="7rmart supermarket";
			String actual=loginpage.istitledisplayed();
			Assert.assertEquals(actual, expected,Constants.invalidusernameError);
		}
		@Test(priority=3,description="user is trying to login with valid username and invalid password")
		public void verifyValidusernameandInvalidPassword() throws IOException {
			String usernamevalue = ExcelUtility.readStringData(2, 0, "loginpages");
			String passwordvalue = ExcelUtility.readStringData(2, 1, "loginpages");
			
			Loginspage loginpage = new Loginspage(driver);
			loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue).clickLoginButton();
			String expected="7rmart supermarket";
			String actual=loginpage.istitledisplayed();
			Assert.assertEquals(actual, expected,Constants.invalidpasswordError);
		} 
		@Test(priority=4,description="user is trying  to login with invalid credentials",groups= {"smoke"},dataProvider = "loginProvider")
		public void verifyINalidusernameandInvalidPassword(String usernamevalue,String passwordvalue) throws IOException {
			/*String usernamevalue = ExcelUtility.readStringData(3, 0, "loginpages");
			String passwordvalue = ExcelUtility.readStringData(3, 1, "loginpages");*/
			
			Loginspage loginpage = new Loginspage(driver);
			loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue).clickLoginButton();
			String expected="7rmart supermarket";
			String actual=loginpage.istitledisplayed();
			Assert.assertEquals(actual, expected,Constants.invalidunpwError);
			
		}	
		@DataProvider(name = "loginProvider")
		public Object[][] getDataFromDataProvider() throws IOException {

		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" },
		// new Object[] {ExcelUtility.getStringData(3,
		// 0,"Login"),ExcelUtility.getStringData(3,1 ,"Login")}
		};
		}
		
		
	}