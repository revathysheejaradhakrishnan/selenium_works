package junit_package;

import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpgm {
	ChromeDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
    @Test
    public void dropdwnmethod()
    {
    	WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
    	Select obj1= new Select(day);
    	obj1.selectByValue("12");
    	// obj1.selectByVisibleText("12");
    	// obj1.selectByIndex(12);    	
    	
    	WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
    	Select obj2=new Select(month);
    	obj2.selectByVisibleText("AUG");
    	// obj2.selectByValue("08");
    	// obj2.selectByIndex(8);
    	
    	WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
    	Select obj3=new Select(year);
    	obj3.selectByIndex(15);
    	// obj3.selectByValue("1998");
    	// obj3.selectByVisibleText("1998");
    	
    	
    }
}
