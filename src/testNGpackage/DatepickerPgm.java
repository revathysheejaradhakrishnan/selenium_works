package testNGpackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DatepickerPgm {
	WebDriver driver;
	
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void datepicker()
	{
		driver.findElement(By.xpath("")).click(); //locate month and year
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		datepickermethod("August 2018","12"); //expected month and date
		
	}

	private void datepickermethod(String expectedmonth, String expecteddate)
	{
		// TODO Auto-generated method stub
		while(true)
		{
			String month=driver.findElement(By.xpath("")).getText(); 
			System.out.println("month="+month);
			
			if(month.equals(expectedmonth))
			{
				break;
			}
			else
			{
				driver.findElement(By.xpath("")).click(); // to click on next month icon(>)
			}
			
			
		} //month selected
		
		
		//select date
		
		List <WebElement> date=driver.findElements(By.xpath(""));
		
		for(WebElement d:date)
		{
			String datetext=d.getText();
			if(datetext.equals(expecteddate))
			{
				d.click();
				System.out.println("Date Selected");
				break;
			}
			
		}
	}

}
