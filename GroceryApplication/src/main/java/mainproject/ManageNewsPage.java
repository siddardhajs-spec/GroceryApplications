package mainproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	
	public WebDriver driver;
	
	public ManageNewsPage(WebDriver driver) {
		this.driver = driver;
        PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath= "//a[@class='btn btn-rounded btn-danger' and @href='https://groceryapp.uniqassosiates.com/admin/news/add']")
	WebElement New;
	@FindBy(xpath= "//textarea[@class='form-control']")
	WebElement EnterNews;
	@FindBy(xpath= "//button[@name='create']")
	WebElement Save;
	@FindBy(xpath= "//a[@class='btn btn-rounded btn-primary']")
	WebElement Search;
	@FindBy(xpath= "//input[@class='form-control']")
	WebElement Title;
	@FindBy(xpath= "//button[@class='btn btn-danger btn-fix']")
	WebElement Searchtitle;
	@FindBy(xpath = "//table/tbody/tr[1]/td[1]")
	WebElement firstNewsResultCell;
	
	public ManageNewsPage clickOnNewInManageNewsField() {
		New.click();
		return this;
	}
	public ManageNewsPage enternewsinnewsfield(String enterNewsField)	{
		EnterNews.sendKeys(enterNewsField);
		return this;
	}
	public ManageNewsPage clickOnSaveInEnterNewsField() {
		Save.click();
		driver.navigate().back();
		driver.navigate().back();
		return this;
	}
	public ManageNewsPage clickOnSearchButton() {
		Search.click();
		return this;
	}
	public ManageNewsPage enterrecentlyupdatednewstitleintitlefield(String entertitleintitlefield) {
		Title.sendKeys(entertitleintitlefield);
        return this;
	}
	public ManageNewsPage clickOnSearchTitleButton() {
		Searchtitle.click();
		return this;
	}
	public boolean isNewsResultVisible() {
		return firstNewsResultCell.isDisplayed();
	}

}
