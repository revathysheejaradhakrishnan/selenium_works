package pomTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomClass.KeralaPptyPage;

public class KeralapptyTest 
{
	WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testlogin()
	{
		KeralaPptyPage obj=new KeralaPptyPage(driver);
		obj.setvalues("revathy", "yh@123");
		obj.login();
	}

}
