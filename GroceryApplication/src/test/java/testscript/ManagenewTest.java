package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationgrocery.TestNgbase;
import constant.Constants;
import page.HomePage;
import page.Loginspage;
import page.Managenewspage;
import utilities.ExcelUtility;

public class ManagenewTest extends TestNgbase {
	HomePage homepage;
	Managenewspage managepage;
	
	@Test(description="user is trying to add news")
	public void verifyuserisabletoaddnews()throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
		Loginspage loginspage = new Loginspage(driver);
		loginspage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
		homepage=loginspage.clickLoginButton();
		 managepage=homepage.clickmanagemoreinfobtn();
		String newsadd=ExcelUtility.readStringData(0, 0, "manageuser");
		managepage.newsbtn().newstext(newsadd).savebtn();
		 String expected = "Enter News Informations";
		String actual = managepage.istextnameDisplayed();
		Assert.assertEquals(actual,expected,Constants.unabletoaddNews);
	
	}
	@Test(description="user is trying to search ")
	public void verifyuserisabletosearch()throws IOException{
		String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
		Loginspage loginspage = new Loginspage(driver);
		loginspage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
		 homepage=loginspage.clickLoginButton();
		HomePage homepage=new HomePage(driver);
		
		managepage=homepage.clickmanagemoreinfobtn();
		String searchnews=ExcelUtility.readStringData(0, 0, "manageuser");
		managepage.newssearch().text(searchnews).search();
		boolean save1 = managepage.istextname1Displayed();
		Assert.assertTrue(save1, Constants.unabletosearchNews);
	}
	
}


