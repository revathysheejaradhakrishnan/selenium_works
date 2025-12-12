package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;


public class Text_verify 
{
	ChromeDriver driver;
	@Before
	public void setup()
	{
     final String url="https://www.google.com/";
	 driver =new ChromeDriver();
	
	}
     @Test
     public void textverify()
     {
    	 String str=driver.getPageSource();
    	 
    	if(str.contains("Google")) 
    	{
    		System.out.println("Pass");
    	}
    	else
    	{
    		System.out.println("Fail");
    	}
     }
     @After
     public void teardown()
     {
    	 driver.quit();
     }
     
}
