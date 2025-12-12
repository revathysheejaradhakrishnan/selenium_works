package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Groupingprogram2 {
	ChromeDriver driver;
	
	@BeforeTest(alwaysRun=true)
	public void setUp()
	{
		System.out.println("BeforeTest method");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1,groups="verify")
	public void urlvalidation()
	{
		System.out.println("url validation method");
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
	
	@Test(priority=2,groups="validation")
	public void titlevalidation()
	{
		System.out.println("title validation method");
		String title=driver.getTitle();
		System.out.println(title);
	}
	
	@Test(priority=3,groups={"logingroup","verify"})
	public void login()
	{
		System.out.println("login method");
		
		WebElement username=driver.findElement(By.id("name"));
		username.sendKeys("revathy");
		
		WebElement pass=driver.findElement(By.name("pass"));
		pass.sendKeys("re343");
		
		WebElement button=driver.findElement(By.name("login"));
		button.click();
		
	}
	
	@AfterTest(alwaysRun=true)
	public void teardown()
	{
		System.out.println("AfterTest method");
		driver.quit();
	}
	

}
