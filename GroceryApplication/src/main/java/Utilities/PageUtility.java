package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	   public void selectDropDownWithValue(WebElement element, String value) {

	        Select object = new Select(element);
	        object.selectByValue(value);
	    }
	   public void selectDropDownWithIndex(WebElement element, String index) {
		   Select object = new Select(element);
		   object.selectByIndex(0);
	   }
	   public void selectDropDownWithVisibleText(WebElement element, String visibletext) {
		   Select object = new Select(element);
		   object.selectByVisibleText(visibletext);
	   }
	   public void clickUsingJavaScriptExecuter(WebElement element, WebDriver Driver) {
		   JavascriptExecutor js = (JavascriptExecutor)Driver;
		   js.executeScript("arguments[0].click();", element);
	   }
	   public void scrollUsingJavaScriptExecuter(WebElement element, WebDriver Driver) {
		   JavascriptExecutor js = (JavascriptExecutor)Driver;
		   js.executeScript("window.scrollBy(0,350)", "");
	   }

}
