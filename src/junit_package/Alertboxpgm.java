package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertboxpgm {
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/HP/Desktop/alert.html");
		driver.manage().window().maximize();
	}
	
	@Test
	public void alertcheck() throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@type='button']")).click();
		Alert alrt=driver.switchTo().alert();
		String text=alrt.getText();
		System.out.println("alert text is : "+text);
		
		Thread.sleep(9000);	 // inorder to show that alert box on screen for 9000seconds.
		
		alrt.accept();
		
			
				
		WebElement firstname=driver.findElement(By.xpath("//input[@name='firstname']"));
		firstname.sendKeys("revathy");
		
		WebElement lastname=driver.findElement(By.xpath("//input[@name='lastname']"));
		lastname.sendKeys("krishnan");
		
		WebElement submitbtn=driver.findElement(By.xpath("//input[@value='submit']"));
		submitbtn.click();
		
		
	}
	

}
