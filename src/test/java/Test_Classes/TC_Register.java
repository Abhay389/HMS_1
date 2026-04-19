package Test_Classes;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import Page_Object.Dashboard;
import Page_Object.Loginpage;
import Page_Object.RegisterPatient;

public class TC_Register extends Base_Class{
	
	
	@Test(priority=0)
	public void loginTests()
	{
		Loginpage p = new Loginpage(driver);
		p.setUsername(username);
		p.setPassword(password);
		p.click();
		
		Dashboard hm = new Dashboard(driver);
		hm.clickPatient();
		hm.registerPatient();
	}
	
	@Test
	public void registerPatient()
	{
		RegisterPatient rp=new RegisterPatient(driver);
		rp.setFirstName("Abhay");
		rp.setLastName("Patel");
		rp.setDob("17", "07", "2000");
		rp.setAge(25);
		rp.setPhone("8840869756");
	    rp.setAilment("Fever");
	    rp.setAddress("C 183 Beta 1");
	    rp.setType(2);
	    rp.clickButton();
		
	}
	
	
}

