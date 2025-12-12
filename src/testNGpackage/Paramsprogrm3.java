package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Paramsprogrm3 {

	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"username","password"})
	
	@Test
	public void login(String Un, String Pass)
	{
		System.out.println(Un);
		System.out.println(Pass);
		
		WebElement name=driver.findElement(By.xpath("//input[@name='ulogin']"));
		name.sendKeys(Un);
		
		WebElement passwrd=driver.findElement(By.xpath("//input[@name='upass']"));
		passwrd.sendKeys(Pass);
		
		WebElement button=driver.findElement(By.xpath("//input[@value='Login']"));
		button.click();
		
		
	}
	
	
}
