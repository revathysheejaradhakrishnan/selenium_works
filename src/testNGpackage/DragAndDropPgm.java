package testNGpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDropPgm {
	ChromeDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://webdriveruniversity.com/Actions/index.html#");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		Actions act=new Actions(driver);
		WebElement source=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement target=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p/b"));
		
		act.dragAndDrop(source,target).perform();
		
	}

}
