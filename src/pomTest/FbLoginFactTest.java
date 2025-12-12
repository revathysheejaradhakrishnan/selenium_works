package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomClass.FbLoginFact;
public class FbLoginFactTest 
{
WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	
	@Test
	public void testlogin()
	{
		FbLoginFact obj=new FbLoginFact(driver); //call constructor of FbPageLogin class(page class)
		obj.setvalues("dfcvcg@gmail.com", "rfgg");
		obj.login();
		
		// Fbcreatepage obj1=new Fbcreatepage(driver);
	}

}
