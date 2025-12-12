package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomClass.FbLoginPage;

public class FbLoginTest {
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
		FbLoginPage obj=new FbLoginPage(driver); //call constructor of FbPageLogin class(page class)
		obj.setvalues("dfcvcg@gmail.com", "rfgg");
		obj.login();
		
		// Fbcreatepage obj1=new Fbcreatepage(driver);
	}

}
