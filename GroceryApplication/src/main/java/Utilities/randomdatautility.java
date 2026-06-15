package Utilities;

import com.github.javafaker.Faker;

public class randomdatautility {

	Faker obj=new Faker();
	public String generateRandomUsername() {
		
		return obj.name().username();
	}
	public String generateRandomPassword() {
		
		return obj.internet().password();
	}
    public String generateFullName() {
		
		return obj.name().fullName();
	}
    public String generateEmailId() {
    	
    	return obj.internet().emailAddress();
    }
    public String generatePhoneNumber() {
    	
    	return obj.phoneNumber().cellPhone();
    }
}
