package mainproject;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utilities.PageUtility;

public class AdminUserPage {
    PageUtility object = new PageUtility();
    public WebDriver driver;

    public AdminUserPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    // Optimized: Uses contains() so extra spaces or class reordering won't break it
    @FindBy(xpath = "//a[contains(@class, 'btn-danger')]")
    WebElement NewUser;
    
    @FindBy(name = "username")
    WebElement Username;
    
    @FindBy(name = "password")
    WebElement Password;
    
    @FindBy(name = "user_type")
    WebElement UserType;
    
    @FindBy(name = "Create")
    WebElement Save;
    
    // Optimized: More flexible locator for the search toggle button
    @FindBy(xpath = "//a[contains(@class, 'btn-primary')]")
    WebElement SearchToggleButton;
    
    @FindBy(name = "un")
    WebElement Searchusername;
    
    @FindBy(name = "ut")
    WebElement Searchdropdown;
    
    @FindBy(name = "Search")
    WebElement Search;
    
    @FindBy(xpath = "//h1[@class='m-0 text-dark']")
    WebElement AdminUsers;
    
    
    public AdminUserPage clickonnew() {
        // Fixes the NoSuchElementException by pausing up to 10 seconds for the page load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(NewUser));
        
        NewUser.click();
        return this;
    }
    
    public AdminUserPage enternewusernameonusernamefield(String usernameValueField) {
        Username.sendKeys(usernameValueField);
        return this;
    }
    
    public AdminUserPage enternewpasswordonusernamefield(String passwordValueField) {
        Password.sendKeys(passwordValueField);
        return this;
    }
    
    public AdminUserPage selectusertype() {
        object.selectDropDownWithVisibleText(UserType, "Admin");
        return this;
    }
    
    public AdminUserPage clickonsave() {
        Save.click();
        return this;
    }
    
    public AdminUserPage clickSearchToggleButton() {
        // Added a quick wait here too since toggle buttons can also suffer from loading delays
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(SearchToggleButton));
        
        SearchToggleButton.click();
        return this;
    }
    
    public AdminUserPage searchnewusernameonusernamefield(String newusernameValueField) {
        Searchusername.sendKeys(newusernameValueField);
        return this;
    }
    
    public AdminUserPage searchusertype() {
        object.selectDropDownWithVisibleText(Searchdropdown, "Admin");
        return this;
    }
    
    public AdminUserPage searchbutton() {
        Search.click();
        return this;
    }
    
    public boolean verifyIfAdminUSersTitleIsVisible() {
        return AdminUsers.isDisplayed();
    }
}