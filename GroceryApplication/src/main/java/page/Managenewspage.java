package page;
import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import net.bytebuddy.implementation.attribute.AnnotationAppender.Target.OnField;

public class Managenewspage {
	
	public WebDriver driver;
	public	Managenewspage(WebDriver driver) {
		
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath ="//a[@class= 'btn btn-rounded btn-danger']")WebElement newsnew;
	@FindBy(xpath="//textarea[@id='news']")WebElement newstextarea;
	@FindBy(xpath="//button[@name='create']")WebElement newssave;
	@FindBy(xpath="//a[@class= 'btn btn-rounded btn-primary']")WebElement managenewssearch;
	@FindBy(xpath="//input[@name= 'un']")WebElement searchtext;
	@FindBy(xpath="//button[@name= 'Search']")WebElement searchbtn;
	@FindBy(xpath = "//h3[text()='Enter News Informations']") WebElement textname;
	@FindBy(xpath = "//h4[text()='Search Manage News']")WebElement textname1;
	
	public Managenewspage newsbtn() {
		newsnew.click();
		return this;
		
	}
	
	public Managenewspage newstext( String newsadd) {
		
		newstextarea.sendKeys(newsadd); 
		return this;
			
		}
	
	public Managenewspage savebtn() {
		newssave.click();
		return this;
	}
	public Managenewspage newssearch() {
		managenewssearch.click();
		return this;
	}
	public Managenewspage text( String searchnews) {
		searchtext.sendKeys(searchnews);
		return this;
	}
	public Managenewspage search() {
		searchbtn.click();
		return this;
		
	}
	
	public String istextnameDisplayed() {
		return textname.getText();
	}
	public boolean istextname1Displayed() {
		return textname1.isDisplayed();
	}
	}
	
	
	
	
	



	
