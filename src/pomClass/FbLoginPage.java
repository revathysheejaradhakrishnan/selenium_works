package pomClass;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FbLoginPage {   // this is the page class
	
	WebDriver driver; //instance variable is driver
	
	//object repository without page factory
	
	By fbemail=By.id("email");
	By fbpassword=By.id("pass");
	By fblogin=By.name("login");
	
	//constructor -used to get browser details from test class(FbLogintest.java)
	public FbLoginPage(WebDriver driver)
	{
		this.driver=driver; //this value is assigned to the instance variable
	}
	
	//method used to give values 
	
	public void setvalues(String Email, String Password)
	{
		// driver.findElemnt(By.id("email").sendKeys(Email)
		
		driver.findElement(fbemail).sendKeys(Email);
		driver.findElement(fbpassword).sendKeys(Password);
	}
	
	//method used to login
	public void login()
	{
		driver.findElement(fblogin).click();
	}

}
