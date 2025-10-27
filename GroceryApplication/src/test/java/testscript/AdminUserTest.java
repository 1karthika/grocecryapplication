package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import automationgrocery.TestNgbase;
import constant.Constants;
import page.AdminUserpage;
import page.HomePage;
import page.Loginspage;
import utilities.ExcelUtility;
import utilities.RandomDataUtility;


public class AdminUserTest extends TestNgbase{
	HomePage homepage;
	AdminUserpage adminpage;
	@Test(description="user is trying to add new user")
	public void verifyWhetherUserIsAbleToAddNewUser() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
		Loginspage loginpage = new Loginspage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
		homepage=loginpage.clickLoginButton();
	    
		adminpage=homepage.clickmoreInfobutton();
		
		RandomDataUtility random=new RandomDataUtility();
		String name =random.randomUsername(); 
		String word = random.randomPassword();
		adminpage.toAddNewUser().enterUserName(name).enterPassword(word).selectusertype().saveNewUser();
	    boolean page = adminpage.isnameDisplayed();
		Assert.assertTrue(page,Constants.unabletoaddnewUser);
		
	}

	@Test(description="user is trying to search newly added member")
	public void verifyWhetherUserIsAbleToSearchNewlyAddedMember() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
		Loginspage loginpage = new Loginspage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
		homepage=loginpage.clickLoginButton();
		
		adminpage=homepage.clickmoreInfobutton();
	    String newuser = ExcelUtility.readStringData(0,0,"homepage");
		adminpage.clickOnSearchButton().serachcurrentuser(newuser).selecttype().clickSearch();
		 boolean page1 = adminpage.isname1Displayed();
		Assert.assertTrue(page1,Constants.unabletosearchUser);
			
	}
	@Test(description="user is trying to reset the user list")
	public void verifyWhetherUerIsAbleToResetTheusersList() throws IOException {
		String usernamevalue = ExcelUtility.readStringData(0, 0, "loginpages");
		String passwordvalue = ExcelUtility.readStringData(0, 1, "loginpages");
		Loginspage loginpage = new Loginspage(driver);
		loginpage.verifyValidUsernameonUsernamefield(usernamevalue).verifyValidPasswordonPasswordfield(passwordvalue);
		homepage=loginpage.clickLoginButton();
		
		adminpage=homepage.clickmoreInfobutton();
		
		adminpage.toReset();
		 boolean page2 = adminpage.isname2Displayed();
			Assert.assertTrue(page2,Constants.unabletoReset);
			
	}
}