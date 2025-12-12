package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplayed {
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver =new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void logomethod()
	{
		WebElement logo=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		boolean a =logo.isDisplayed();
		System.out.println("Logo is displayed" +a);
	}
	
	@Test
	public void radiobtnmethod()
	{
		WebElement radiobutton=driver.findElement(By.xpath("//input[@type='radio']"));
		radiobutton.click();
		boolean b=radiobutton.isSelected();
		System.out.println("Radio Button is selected :"+b);
	}
	
	@Test
	public void checkboxmethd()
	{
		WebElement checkbox=driver.findElement(By.xpath("//input[@type='checkbox']"));
		checkbox.click();
		boolean c=checkbox.isEnabled();
		System.out.println("Checkbox is selected"+c);
		
	}

}
