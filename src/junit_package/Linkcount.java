package junit_package;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
ChromeDriver driver;
	
	
	@Before // import
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();     // to maximize browser window
		
	}
	
	@Test
	public void link()
	{
		WebElement forget=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
		String link=forget.getDomAttribute("href");
		System.out.println(link);
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();                               // to get the size of list means no of links in list.
		System.out.println("No of Links"+" "+linkcount);	
		
		if (linkcount==30)
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
		for(WebElement e: li)
		{
			String lin=e.getDomAttribute("href"); // links of each webelement from the list li
			String linktext =e.getText(); // to get the text of each webelement 
			System.out.println(lin+"---->"+linktext);
		}
		
		}
	

}
