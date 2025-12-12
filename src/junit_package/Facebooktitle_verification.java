package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;


public class Facebooktitle_verification {
	
	ChromeDriver driver;
	
	
	@Before // import
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();     // to maximize browser window
		
	}
	
	
	@Test  // import
	public void facebooktitle()
	{
		String expected_title="Facebook – log in or sign up";
		
		String actual_title=driver.getTitle();
		System.out.println(actual_title);
		
		if(expected_title.equals(actual_title))
		{
			System.out.println("Title Matching");
		}
		else
		{
			System.out.println("Not Matching");
		}
		
	}
	
	@After //import
	public void teardown()
	{
		driver.quit(); // to close all browser windows after opening Before annotation
		// driver.close();
		
	}

}
