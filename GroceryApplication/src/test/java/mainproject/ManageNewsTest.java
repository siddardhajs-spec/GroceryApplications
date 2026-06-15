package mainproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;

public class ManageNewsTest extends Base{
	HomePage obj12;
	ManageNewsPage obj17;
	@Test(description="User is tring to search for newly added news")
	public void verifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
		String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
		String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
		LoginPage obj11 = new LoginPage(driver);
		obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
		obj12 = obj11.clickingsigninbutton();
		obj17=obj12.clickonmanagenews();
		obj17.clickOnNewInManageNewsField();
		String enterNewsField= ExcelUtility.readStringData(0, 0, "ManageNews");
		obj17.enternewsinnewsfield(enterNewsField).clickOnSaveInEnterNewsField().clickOnSearchButton();
		String entertitleintitlefield=ExcelUtility.readStringData(0, 0, "ManageNews");
		obj17.enterrecentlyupdatednewstitleintitlefield(entertitleintitlefield).clickOnSearchTitleButton();
		Assert.assertTrue(obj17.isNewsResultVisible(), Constant.UNABLETOVIEWNEWSTITLEERROR);
		
	}

}
