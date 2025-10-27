package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.Pageutility;

public class AdminUserpage {
	Pageutility pages=new Pageutility();
	public WebDriver driver;
	public AdminUserpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']") WebElement createNew;
	@FindBy(id ="username") WebElement enterUserName; 
	@FindBy(id = "password")WebElement enterPassword;
	@FindBy(id = "user_type")WebElement userType;
	@FindBy(xpath = "//button[@type='submit' and @name='Create']")WebElement save;
	@FindBy(xpath="//a[contains(@href,'javascript:void(0)')and contains(@class,'btn-primary')]") WebElement serachbtn;
	 @FindBy(id="un") WebElement searchuser;
	 @FindBy(id="ut") WebElement type;
	 @FindBy(name="Search") WebElement btnSerach;
	@FindBy(xpath = "//a[@class='btn btn-rounded btn-warning']") WebElement reset;
	@FindBy(xpath = "//h3[@class='card-title']")WebElement name;
	@FindBy(xpath="//h1[@class= 'm-0 text-dark']")WebElement managednews;
	@FindBy(xpath = "//h4[text() = 'Search Admin Users']")WebElement name1;
	@FindBy(xpath = "//h4[text()='Admin Users']")WebElement name2;
	@FindBy(xpath="//i[@class= 'icon fas fa-check']")WebElement alert;
	
	
	public AdminUserpage toAddNewUser() {
		createNew.click();
		return this;
		
	}
	public AdminUserpage enterUserName(String name) {
		enterUserName.sendKeys(name);
		return this;
	}
	public AdminUserpage enterPassword(String word) {
		enterPassword.sendKeys(word);
		return this;
	}
	public AdminUserpage selectusertype() {
		 pages.selectDragDropWithVisibleText(userType, "Admin");//by page utility
		 return this;
	}
	
	
	public AdminUserpage saveNewUser() {
		save.click();
		return this;
	}
	public AdminUserpage clickOnSearchButton() {
		 serachbtn.click();
		 return this;
	 }
	 public AdminUserpage serachcurrentuser(String newuser) {
		 searchuser.sendKeys(newuser);
		 return this;
	 }
	 public AdminUserpage selecttype() {
		 pages.selectDragDropWithVisibleText(type, "Admin");//by page utility
		 return this;
		 
		
	 }
	
	
	 
		
	  public AdminUserpage clickSearch() {
		 btnSerach.click();
		 return this;
	 }
	public AdminUserpage toReset() {
		reset.click();
		return this;
	}
	
	
	public boolean ismanagenewsDisplayed() {
	    return managednews.isDisplayed(); 
	}

	public boolean isnameDisplayed() {
		return alert.isDisplayed();
	}
	public boolean isname1Displayed() {
		return name1.isDisplayed();
	}
	public boolean isname2Displayed() {
		return name2.isDisplayed();
	}
	
	
		
	
		
	}
