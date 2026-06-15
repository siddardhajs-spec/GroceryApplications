package mainproject;

import java.io.IOException;
import org.testng.Assert; // Correct TestNG import
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Constant.Constant;

public class LoginTest extends Base {

	
	HomePage home;
	@Test(priority = 1, description = "User Is Trying To Login With Valid Credentials", groups = ("smoke"))
	public void verifyuserloginwithvalidcredentials() throws IOException {

		String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
		LoginPage obj11 = new LoginPage(driver);
		obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
		home=obj11.clickingsigninbutton();
        
		boolean dashboardValue = obj11.verifywhetherdashboardIsDiplayed();

		Assert.assertTrue(dashboardValue, Constant.VALIDCREDENTIALERROR);
	}
    
	@Test(priority = 2, description = "User Is Trying To Login With Invalid Credentials", retryAnalyzer = Retry.Retry.class)
	public void verifyuserloginwithinvalidcredentials() throws IOException {
		String usernameValue = ExcelUtility.readStringData(1, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(1, 1, "LoginMainProject");
		LoginPage obj10 = new LoginPage(driver);
		obj10.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue).clickingsigninbutton();
		String actual = obj10.verifylogintextIsDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected,Constant.INVALIDCREDENTIALERROR);
	}

	@Test(priority = 3, description = "User Is Trying To Login With invalid username")
	public void verifyuserloginwithinvalidusername() throws IOException {
		String usernameValue = ExcelUtility.readStringData(2, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(2, 1, "LoginMainProject");
		LoginPage obj10 = new LoginPage(driver);
		obj10.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue).clickingsigninbutton();

		String actual = obj10.verifylogintextIsDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.INVALIDUSERNAMEERROR);
	}

	@Test(priority = 4, description = "User Is Trying To Login With Invalid Password", groups = ("smoke"), dataProvider="loginData")
	public void verifyuserloginwithinvalidpassword(String usernameValue, String passwordValue) throws IOException {
		//String usernameValue = ExcelUtility.readStringData(3, 0, "LoginMainProject");
		//String passwordValue = ExcelUtility.readStringData(3, 1, "LoginMainProject");
		LoginPage obj10 = new LoginPage(driver);
		obj10.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue).clickingsigninbutton();

		String actual = obj10.verifylogintextIsDisplayed();
		String expected = "7rmart supermarket";
		Assert.assertEquals(actual, expected, Constant.INVALIDPASSWORDERROR);
	}

	@DataProvider(name = "loginData")
	public Object[][] getDataFromDataProvider() {

		return new Object[][] { new Object[] { "admin", "admin22" }, new Object[] { "admin123", "123" }, };
	}
}
