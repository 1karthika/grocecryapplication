package page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	
	
		
			public WebDriver driver;
		public	HomePage(WebDriver driver) {
			
		this.driver=driver;
		PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath= "//img[contains(@src,'com/public/assets/admin/dist/img/avatar5.png')]") WebElement Admin;
		@FindBy(xpath= "//a[@class= 'dropdown-item' and @href='https://groceryapp.uniqassosiates.com/admin/logout']") WebElement Logout;
		@FindBy(xpath="//a[@class= 'small-box-footer' and @href='https://groceryapp.uniqassosiates.com/admin/list-admin']") WebElement more;
		@FindBy(xpath="//a[contains( @href,'https://groceryapp.uniqassosiates.com/admin/list-news')and contains(@class,'small-box-footer')]")WebElement managenews;
		
		@FindBy(xpath="//b[text()= '7rmart supermarket']") WebElement text;
		public HomePage clickAdminButton() {
			Admin.click();
			return this;
		}
		
		public Loginspage clickLogOutbutton() {
			
			Logout.click();
			return new Loginspage(driver);
		}
		public AdminUserpage clickmoreInfobutton() {
			more.click();
			return new AdminUserpage(driver);
		}
		public Managenewspage clickmanagemoreinfobtn() {
			managenews.click();
			return new Managenewspage(driver);
		}
		
		public String istitledisplayed()  {
			return text.getText();
			
		}
			
		
		
		
		
		
}

