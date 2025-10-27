package automationgrocery;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constants; 

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ScreenShotutility;

public class TestNgbase {
	Properties prop;
	
	FileInputStream file; 
	
		public WebDriver driver;
		@BeforeMethod(alwaysRun=true)
		@Parameters("browsers")
		public void initializeBrowser(String browsers) throws IOException {
			prop=new Properties();
			file=new FileInputStream(Constants.configfile);
			prop.load(file);
			
			if(browsers.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver(); 	
			}
			else if(browsers.equalsIgnoreCase("firefox")) {
				driver=new FirefoxDriver();
			}
			else if(browsers.equalsIgnoreCase("edge")) {
				WebDriverManager.edgedriver().clearResolutionCache().forceDownload().setup();
				driver=new EdgeDriver();
			}
			// initialize web driver (CHROME HERE)
		//	driver=new FirefoxDriver(); call browser Fire fox
		  //  driver=new EdgeDriver();
		/*	WebDriverManager.edgedriver() .clearResolutionCache()
			 .forceDownload().setup();
			driver= new EdgeDriver();*/
			driver.get(prop.getProperty("url"));//get the page in minimized form
			driver.manage().window().maximize();//to maximize the window
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
			}
		@AfterMethod(alwaysRun=true)
		public void closeBrowser(ITestResult itestresult) throws IOException{
			if(itestresult.getStatus()==ITestResult.FAILURE) {
				ScreenShotutility screenshotutility=new ScreenShotutility();
				screenshotutility.getScreenshot(driver, itestresult.getName());
			}
			 // driver.close();
			//driver.quit();
		}


		public static void main(String[] args) {
			// TODO Auto-generated method stub

		}

	}
	


