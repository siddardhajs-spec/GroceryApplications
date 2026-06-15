package mainproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtility;

public class LoginPage {
	WaitUtility object=new WaitUtility();
	public WebDriver driver; 
		
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(name= "username")
	WebElement username;
	@FindBy(name= "password")
	WebElement password;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement submit;
	@FindBy(xpath = "//p[text()='Dashboard']")
	WebElement dashboard;
	@FindBy(xpath = "//b[text()='7rmart supermarket']")
	WebElement supermarket;
	
	public LoginPage enterusernameonusernamefield(String usernameValue) {
		username.sendKeys(usernameValue);
		return this;
	}
     public LoginPage enterpasswordonusernamefield(String passwordValue) {
			password.sendKeys(passwordValue);
			return this;
     }
		
     public HomePage clickingsigninbutton() {
    	 object.waitUntilElementToBeClickable(driver, submit);
    	 submit.click();
    	 return new HomePage(driver);
     }
     public boolean verifywhetherdashboardIsDiplayed() {
    	 
    	 return dashboard.isDisplayed();
     }
     public String verifylogintextIsDisplayed() {
    	 
    	 return supermarket.getText();
     }
}
