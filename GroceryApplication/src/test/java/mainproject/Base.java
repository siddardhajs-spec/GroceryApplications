package mainproject;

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

import Constant.Constant;
import Utilities.ScreenshotUtility;

public class Base {

	public WebDriver driver; // web driver is a pre-defined interface
    Properties prop;
    FileInputStream flo;
	@BeforeMethod(alwaysRun=true)
	@Parameters("browsers")
	
	public void initialisebrowser(String browsers) throws IOException {
		prop=new Properties();
		flo=new FileInputStream(Constant.CONFIGFILE);
		prop.load(flo);//load method is used to load the file not just read it. It is a pre-defined method
		if(browsers.equalsIgnoreCase("chrome")) { //equals ignore case is used to avoid case sensitivity
			driver = new ChromeDriver();          //if we give Fire fox in caps here and without caps in testNG, it will create problems. Hence we use equals ignore case
		} else if(browsers.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if(browsers.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}			
		// driver=new FirefoxDriver();
		driver.get(prop.getProperty("URL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		

	}

	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException {// ITestResult is a predefined interface used
																			// maintain the life cycle of a test case as
																			// it gives info if a test case has
																			// passed/failed/skipped
		if (itestresult.getStatus() == ITestResult.FAILURE) {// if test case status is a failure, if loops gets executed
			ScreenshotUtility screenshotutility = new ScreenshotUtility();// creating object for screenshot utility
																			// class
			screenshotutility.getScreenshot(driver, itestresult.getName());// getName is used to fetch name of failed
																			// test case
		}
		// driver.close();
		// driver.quit();
	}

}
