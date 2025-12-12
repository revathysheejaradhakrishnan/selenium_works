package testNGpackage;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class WindowHandlerpgm1 {
	
	WebDriver driver;
	
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void windowhandler() throws Exception
	{
		String ParentWindow=driver.getWindowHandle(); // to get the details of parent window(initial)(single window)
		System.out.println("The title of parent window google is:"+driver.getTitle());
		
		//driver.switchTo().newWindow(WindowType.WINDOW); 
		driver.switchTo().newWindow(WindowType.TAB); // switched to new tab
		driver.get("https://www.facebook.com");
		System.out.println("The title of next window facebook is:"+driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com");
		System.out.println(driver.getTitle());
		
		ArrayList <String> windowdetails=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(windowdetails.get(1)); //to switch to first window
		System.out.println(driver.getTitle());
		Thread.sleep(3000);	
		
		driver.switchTo().window(ParentWindow);
		
		
	}
	
	@AfterTest
	public void ends()
	{
		//driver.close();
		driver.quit();
	}

}
