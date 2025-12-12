package junit_package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodepgmFB {
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void linktest()
	{
		List <WebElement> li=driver.findElements(By.tagName("a"));
		System.out.println("The no of links are:" +li.size());
		
		
		for (WebElement ele : li)
		{
			String eachlink= ele.getDomAttribute("href");
			verify(eachlink); // verify is method
		}
	}

	private void verify(String eachlink)  {
		// TODO Auto-generated method stub
		try
		{
		URI obj=new URI(eachlink);
		HttpURLConnection conn=(HttpURLConnection)obj.toURL().openConnection();
		if(conn.getResponseCode()==200)
		{
			System.out.println("Success response code is:"+eachlink);
		}
		else if(conn.getResponseCode()==404)
		{
			System.out.println("Broken link response code is:"+eachlink);
		}
		else
		{
			System.out.println("Invalid link:"+eachlink);
		}
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());		
		}
	}

}
