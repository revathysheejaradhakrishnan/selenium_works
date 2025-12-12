package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorspgm {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void fblogin()
	{
		// driver.findElement(By.id="email")).sendKeys("abc@gmail.com");
		
		WebElement email= driver.findElement(By.id("email"));  // By import cheynm..web element import cheynm
		email.sendKeys("abc@gmail.com");
		
		
		WebElement password=driver.findElement(By.id("pass"));
		password.sendKeys("fdf67");
		
		WebElement loginbutton= driver.findElement(By.name("login")); // id is dynamic so name is used
		loginbutton.click();
	}
	@After
	public void teardown() 
	{
		driver.quit();
	}
}
