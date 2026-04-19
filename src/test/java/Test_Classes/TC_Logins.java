package Test_Classes;

import org.testng.annotations.Test;

import Page_Object.Loginpage;

public class TC_Logins extends Base_Class {
	
	@Test
	public void loginTests()
	{
		Loginpage p = new Loginpage(driver);
		p.setUsername(username);
		p.setPassword(password);
		p.click();
	}
	

}
