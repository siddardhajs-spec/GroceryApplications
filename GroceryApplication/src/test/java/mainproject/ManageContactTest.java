package mainproject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Constant.Constant;
import Utilities.randomdatautility;



public class ManageContactTest extends Base{
	HomePage obj12;
	ManageContactPage obj15;
	
	@Test(description="User is tring to edit more information in Manage Contact Page")
	public void verifyWhetherUserIsAbleToAddNewAdminUser() throws IOException {
	String usernameValue = ExcelUtility.readStringData(0, 0, "LoginMainProject");
	String passwordValue = ExcelUtility.readStringData(0, 1, "LoginMainProject");
	LoginPage obj11 = new LoginPage(driver);
	obj11.enterusernameonusernamefield(usernameValue).enterpasswordonusernamefield(passwordValue);
	obj12 = obj11.clickingsigninbutton();
	obj15=obj12.clickonmanagecontact();
	obj15.clickonactionbutton();
	randomdatautility obj16=new randomdatautility();
	String phoneNumberValueField = obj16.generatePhoneNumber();//ExcelUtility.readStringData(0, 0, "AdminMainProject");
	String emailIDValueField = obj16.generateEmailId();//ExcelUtility.readStringData(0, 1, "AdminMainProject");
    String addressValueField= ExcelUtility.readStringData(0, 0, "ManageContact");
    obj15.enterphonenumberonphonenumbervaluefield(phoneNumberValueField).enteremailidonemailvaluefield(emailIDValueField).entereaddressonaddressvaluefield(addressValueField).clickonupdatebutton();
    
    
    boolean ContactUsValues=obj15.verifyIfContactUsFieldsHaveBeenUpdated();
	Assert.assertTrue(ContactUsValues,Constant.UNABLETOVIEWUPDATESINFOERROR);
	}
	
	
	
}
