package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paramsprogram2 {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"Username","Password"})

	@Test
	public void loginfb(String Username, String Password)
	{
		System.out.println(Username);
		System.out.println(Password);
		
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys(Username);
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys(Password);
		
		WebElement loginbutton=driver.findElement(By.name("login"));
		loginbutton.click();
	}
	
	@BeforeTest
	public void teardown()
	{
		driver.quit();
	}
	
}
