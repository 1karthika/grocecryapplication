package testscript;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import automationgrocery.*;
import constant.Constants;
import page.HomePage;
import page.Loginspage;
import utilities.ExcelUtility;



		

		public class HomeTest extends TestNgbase 
		{
			
			HomePage homepage;
			
			@Test(description="user is trying to logout")
			public void verifyUserisabletologout() throws IOException
			{
				String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
				String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
				Loginspage loginpage = new Loginspage(driver);
				loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
			homepage=loginpage.clickLoginButton();
				
				homepage.clickAdminButton();
				loginpage=homepage.clickLogOutbutton();
				String expected="7rmart supermarket";
				String actual=loginpage.istitledisplayed();
				Assert.assertEquals(actual, expected,Constants.invalidcredentialError);
			}
		}
