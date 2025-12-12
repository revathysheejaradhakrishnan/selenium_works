package testNGpackage;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoSitePgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void testing() throws Exception
	{
		WebElement rightclickbutn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions actobj=new Actions(driver);
		actobj.contextClick(rightclickbutn);
		actobj.perform();
		
		WebElement edit=driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
		edit.click();
		
		Alert alrt1=driver.switchTo().alert();
		String text=alrt1.getText();
		System.out.println("The text inside alert box is: "+text);
		Thread.sleep(3000);
		alrt1.accept();
		
		WebElement doubleclickbutn=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		actobj.doubleClick(doubleclickbutn);
		actobj.perform();
		
		Alert alrt2=driver.switchTo().alert();
		String text2=alrt2.getText();
		System.out.println("The text inside alert box 2 is :"+text2);
		Thread.sleep(3000);
		alrt2.accept();
		
	}

}
