package junit_package;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshotprogram2 {
	ChromeDriver driver;
	
	
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void amazonscreenshotmthd() throws Exception
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("./screenshot/amazon.png"));  //--->  ./foldername in project/nameofscreenshot.png
		
		System.out.println("Screenshot Saved Successfully");
		//javascript executor is used to access the browser features.
		JavascriptExecutor js=(JavascriptExecutor)driver; 
		js.executeScript("scrollBy(0,2500)"); // for scrolling downwards(x,y)
		
		Thread.sleep(4000);
		
		File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1,new File("./screenshot/amazon2.png"));
		System.out.println("Screenshot of scrolldown page Saved Successfully");
		
		js.executeScript("scrollBy(0,8000)");
		File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2,new File("./screenshot/amazon3.png"));
		
		Thread.sleep(4000);
		
		
		
		
		
	}

}
