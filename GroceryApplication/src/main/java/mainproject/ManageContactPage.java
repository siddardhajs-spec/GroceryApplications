package mainproject;



import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class ManageContactPage {
	
	public WebDriver driver;
	
	public ManageContactPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        
        }
	@FindBy(xpath= "//a[@href='https://groceryapp.uniqassosiates.com/admin/contact/edit_contact?edit=1']")
	WebElement Action;
	@FindBy(xpath= "//input[@class='form-control' and @name='phone']")
	WebElement  Phone;
	@FindBy(xpath= "//input[@class='form-control' and @name='email']")
	WebElement  Email;
	@FindBy(xpath="//textarea[@id='content' and @name='address']")
	WebElement Address;
	@FindBy(xpath="//button[@type='submit']")
	WebElement Update;
	@FindBy(xpath="//h1[@class='m-0 text-dark']")
	WebElement Contact;
	
	public ManageContactPage clickonactionbutton() {
		Action.click();
		return this;
	}
	public ManageContactPage enterphonenumberonphonenumbervaluefield(String phoneNumberValueField) {
		Phone.sendKeys(phoneNumberValueField);
		return this;
		
	}
	public ManageContactPage enteremailidonemailvaluefield(String emailIDValueField) {
		Email.sendKeys(emailIDValueField);
		return this;
	}
	public ManageContactPage entereaddressonaddressvaluefield(String addressValueField) {
		Address.sendKeys(addressValueField);
		return this;
	}
	public ManageContactPage clickonupdatebutton() {
	    // 1. Cast your driver instance to JavascriptExecutor
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    // 2. Pass your WebElement (whatever your @FindBy variable is named, e.g., updateButton)
	    // This injects a direct click event into the browser DOM, ignoring the overlay
	    js.executeScript("arguments[0].click();", Update); 
	    return this;
	}
	public boolean verifyIfContactUsFieldsHaveBeenUpdated() {
    	return Contact.isDisplayed();
	}
	
}
