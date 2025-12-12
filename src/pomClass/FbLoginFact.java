package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginFact {
WebDriver driver;
	
	//locating web elements with using page factory
	
	@FindBy(id="email")
	WebElement fbmail;   //WebElement fbemail=driver.findElement(id="email")
	
	@FindBy(id="pass")WebElement fbpass;
	@FindBy(name="login")WebElement fblog;
	
	public FbLoginFact(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this); //initialise/locate web elements
	}
	
	public void setvalues(String Email, String Password)
	{
		//driver.findElement(By.id("email"));
		
		fbmail.sendKeys(Email);
		fbpass.sendKeys(Password);
		
	}
	public void  login()
	{
		fblog.click();
	}
	
	

}
