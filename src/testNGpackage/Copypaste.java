package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copypaste {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() 
	{
		WebElement fullname=driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		fullname.sendKeys("revathy");
	
		//copy value of fullname field 
		
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL); // presses control key, ctrl+a
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL); // Ctrl+c

		
		//paste the value of name to email id field
		WebElement mail=driver.findElement(By.xpath("//input[contains(@id,'login')]"));
		act.keyDown(mail,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL); //ctrl+v
		act.perform(); // to execute all actions
		
	}
	

}
