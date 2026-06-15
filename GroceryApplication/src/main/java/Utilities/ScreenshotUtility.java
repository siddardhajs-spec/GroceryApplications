package Utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtility {
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException { //parameterized method using driver and a variable

		  TakesScreenshot scrShot = (TakesScreenshot) driver; //TakesScreenshot is an interface used to capture screenshot
		  File screenShot = scrShot.getScreenshotAs(OutputType.FILE);//captured screenshot is temporarily stored in a file

		  String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date());

		  File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");// create file in directory
		  if (!f1.exists()) {//sys.getproperty is to fetch local path where screenshot is stored. Output screenshot is a folder

		  f1.mkdirs();//this method is to check if folder got created if not mkdirs will re-execute and folder will be created again
		  }
		  String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp
		  + ".png";//file name contains method name of failed test case current date and time
		  // String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		  // ".png";

		  File finalDestination = new File(destination);//a new fileDestination is created
		  FileHandler.copy(screenShot, finalDestination);//screenshot temporarily stored in FinalDestination
		  }
}
	
	
