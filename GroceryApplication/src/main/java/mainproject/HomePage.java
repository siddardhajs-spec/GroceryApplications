 package mainproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
		
		public WebDriver driver; 
			
		public HomePage(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//a[@class=\"nav-link\" and @data-toggle='dropdown']")
		WebElement Admin;
		@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/logout' and @class='dropdown-item']")
		WebElement Logout;
		@FindBy(xpath = "//a[@class='small-box-footer' and @href='https://groceryapp.uniqassosiates.com/admin/list-admin']")
		WebElement Moreinfo;
		@FindBy(xpath = "//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and @class=\"small-box-footer\"]")
		WebElement ManageContact;
		@FindBy(xpath ="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")
		WebElement ManageNews;
		@FindBy(xpath ="//a[@href=\"https://groceryapp.uniqassosiates.com/admin/login\"]")
		WebElement LoginTextDisplayed;
		
		
		
		public HomePage clickonadminbutton() {
			Admin.click();
			return this;
		}
		public LoginPage clickonlogoutbutton() {
			Logout.click();
			return new LoginPage(driver);
		}
		
		public AdminUserPage clickonmoreinfobutton() {
			Moreinfo.click();
			return new AdminUserPage(driver);
		}
		
		public ManageContactPage clickonmanagecontact() {
			ManageContact.click();
			return new ManageContactPage(driver);
		}
		public ManageNewsPage clickonmanagenews() {
			ManageNews.click();
			return new ManageNewsPage(driver);
		}
		public boolean verifylogintextIsDisplayed() {
			return LoginTextDisplayed.isDisplayed();
		}
		
}

		

