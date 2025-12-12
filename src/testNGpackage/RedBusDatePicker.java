package testNGpackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RedBusDatePicker {
	WebDriver driver;
	
	@BeforeTest
	public void beforetest()
	{
		driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}

	
	@Test
	public void redbustest()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[1]/div/div/div[2]")).click();
		
		datepickermethod("December 2025","25");
	}


	private void datepickermethod(String expectedmonth, String expecteddate) 
	{
		// TODO Auto-generated method stub
		while(true)
		{
			String month=driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/div/p[1]")).getText();
            System.out.println("month="+month);
            
            if(month.equals(expectedmonth))
            {
            	break;
            }
            else
            {
            	driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/i[2]"));
            }
		}
		
		List <WebElement> date=driver.findElements(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li[]/div/div/span"));
		
		for(WebElement d:date)
		{
			String datetext=d.getText();
			if(datetext.equals(expecteddate))
			{
				d.click();
				System.out.println("date selected");
				break;
			}
		}
	}
}
