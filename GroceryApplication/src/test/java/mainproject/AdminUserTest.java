package mainproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import Utilities.randomdatautility;

public class AdminUserTest extends Base {
	AdminUserPage obj13;
	HomePage obj12;

	@Test(description = "User is tring to search the newly added admin user")
	public void verifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {

		String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
		LoginPage obj11 = new LoginPage(driver);
		obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
		obj12 = obj11.clickingsigninbutton();
		obj13 = obj12.clickonmoreinfobutton();

		randomdatautility obj = new randomdatautility();
		String usernameValueField = obj.generateRandomUsername();// ExcelUtility.readStringData(0, 0,
																	// "AdminMainProject");
		String passwordValueField = obj.generateRandomPassword();// ExcelUtility.readStringData(0, 1,
																	// "AdminMainProject");
		String newusernameValueField = ExcelUtility.readStringData(0, 0, "AdminMainProject");
		obj13.clickonnew().enternewusernameonusernamefield(usernameValueField)
				.enternewpasswordonusernamefield(passwordValueField).selectusertype().clickonsave();
	}

	@Test(description = "User is tring to search the newly added admin user")
	public void verifyWhetherUserIsAbleToSearchNewAdminUser() throws IOException {

		String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
		LoginPage obj11 = new LoginPage(driver);
		obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
		obj12 = obj11.clickingsigninbutton();
		obj13 = obj12.clickonmoreinfobutton();
		obj12.clickonmanagecontact();

		randomdatautility obj = new randomdatautility();
		String usernameValueField = obj.generateRandomUsername();// ExcelUtility.readStringData(0, 0,
																	// "AdminMainProject");
		String passwordValueField = obj.generateRandomPassword();// ExcelUtility.readStringData(0, 1,
																	// "AdminMainProject");
		String newusernameValueField = ExcelUtility.readStringData(0, 0, "AdminMainProject");
		obj13.clickSearchToggleButton().searchnewusernameonusernamefield(newusernameValueField).searchusertype()
				.searchbutton();
		boolean AdminUsersValue = obj13.verifyIfAdminUSersTitleIsVisible();
		Assert.assertTrue(AdminUsersValue, Constant.UNABLETOACCESSMOREINFOERROR);

	}

}
