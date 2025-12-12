package junit_package;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotprogrm {
	ChromeDriver driver;
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void screenshot() throws IOException
	{
		File s= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); 
		FileHandler.copy(s,new File("C:\\Users\\HP\\Desktop\\selenium works\\screenshot\\Screenshot1.png")); //path+name of screenshot(Screenshot.png).
		
		
		WebElement loginbutton=driver.findElement(By.xpath("//button[@name='login']"));
		File s1= loginbutton.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("C:\\Users\\HP\\Desktop\\selenium works\\screenshot\\LoginButtonScreenshot.png"));
	}

}
