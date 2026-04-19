package Page_Object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
    WebDriver ldriver; //localdriver
	
	public Dashboard(WebDriver rdriver)  //remotedriver
	{
		ldriver=rdriver; //reassigning rdriver into ldriver
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(linkText="Patients")
	WebElement Patient;
	@FindBy(xpath="//*[@id=\"side-menu\"]/li[3]/ul/li[1]/a")
	WebElement register;
	
	
	public void clickPatient()
	{
		Patient.click();
	}
	public void registerPatient()
	{
		register.click();
	}
	
	
	
	
	

}


