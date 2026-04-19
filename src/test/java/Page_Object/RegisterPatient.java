package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegisterPatient {
WebDriver ldriver; //localdriver
	
	public RegisterPatient(WebDriver rdriver)  //remotedriver
	{
		ldriver=rdriver; //reassigning rdriver into ldriver
		PageFactory.initElements(rdriver, this);
	}
	@FindBy(name="pat_fname")
	WebElement firstname;
	@FindBy(name="pat_lname")
	WebElement lastname;
	@FindBy(name="pat_dob")
	WebElement dob;
	@FindBy(name="pat_age")
	WebElement age;
	@FindBy(name="pat_addr")
	WebElement address;
	@FindBy(name="pat_phone")
	WebElement phone;
	@FindBy(name="pat_ailment")
	WebElement ailment;
	@FindBy(name="pat_type")
	WebElement type;
	@FindBy(xpath="//*[@id=\"wrapper\"]/div[3]/div/div/div[2]/div/div/div/form/button")
	WebElement addPatient;
	
	
	
	public void setFirstName(String ename)
	{
		firstname.sendKeys(ename);
	}
	public void setLastName(String elname)
	{
		lastname.sendKeys(elname);
	}
	public void setDob(String dd, String mm, String yy)
	{
		dob.sendKeys(dd);
		dob.sendKeys(mm);
		dob.sendKeys(yy);
		
	}
	public void setAge(int eage)
	{
		age.sendKeys(String.valueOf(eage));
	}
	public void setAddress(String addr)
	{
		address.sendKeys(addr);
	}
	public void setPhone(String ephone)
	{
		phone.sendKeys(ephone);
	}
	public void setAilment(String eailment)
	{
		ailment.sendKeys(eailment);
	}
	public void setType(int a)
	{
		Select st=new Select(type);
		st.selectByIndex(a);
		
	}
	public void clickButton()
	{
		addPatient.click();
	}
	
	

}
