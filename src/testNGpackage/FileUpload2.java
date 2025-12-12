package testNGpackage;


import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload2 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws Exception
	{
		WebElement btton= driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		btton.click();
		fileUpload("C:\\Users\\HP\\Downloads\\Spiral_Model_Annual_Day_Example.docx");
	}
	
	public void fileUpload(String p) throws Exception 
	{
		//to set or store the file path into the clipboard
		 StringSelection strSelection= new StringSelection(p);
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, null);
		 
		 Robot rob=new Robot();
		 rob.delay(2000); // or Thread.sleep(2000)
		 
		 rob.keyPress(KeyEvent.VK_CONTROL);
		 rob.keyPress(KeyEvent.VK_V);
		 rob.keyRelease(KeyEvent.VK_V);
		 rob.keyRelease(KeyEvent.VK_CONTROL);
		 
		 rob.keyPress(KeyEvent.VK_ENTER);
		 rob.keyRelease(KeyEvent.VK_ENTER);
		 
		 
		 
	}

}
