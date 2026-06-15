package mainproject;



import java.io.IOException;

import org.testng.annotations.Test;

import Constant.Constant;

import org.testng.Assert;



public class HomeTest extends Base{
	 HomePage obj12;
	@Test(description="User is tring to add a new user in the Admin User Page")
public void verifyuserloginwithvalidcredentials() throws IOException {
		
		String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
		LoginPage obj11 = new LoginPage(driver);
		obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
		obj12=obj11.clickingsigninbutton();
		
		
		obj12.clickonadminbutton();
		obj11=obj12.clickonlogoutbutton();
		
		
		
		String actual=obj11.verifylogintextIsDisplayed();
		String expected="7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.UNABLETOLOGOUTERROR);
	
		}
}

