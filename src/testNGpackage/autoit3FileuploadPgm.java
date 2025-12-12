package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class autoit3FileuploadPgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver =new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		Thread.sleep(3000);
		
		Runtime.getRuntime().exec("C:\\Users\\HP\\Desktop\\revathy\\autoit3.exe");
		Thread.sleep(3000);
	}
	
	

}
