package junit_package;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Amazonpgm {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		WebElement search=driver.findElement(By.xpath("//input[@name='field-keywords']"));
		search.sendKeys("mobile");
		
		WebElement srchbutton=driver.findElement(By.xpath("//input[@value='Go']"));
		srchbutton.click();
	
		WebElement bestseller=driver.findElement(By.xpath("//a[@href='/gp/bestsellers/?ref_=nav_cs_bestsellers']"));
		bestseller.click();
		
		WebElement product=driver.findElement(By.xpath("//a[@role='link']"));
		product.click();
		
		WebElement addtocartbtn=driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
		addtocartbtn.click();
		
		WebElement hellosignin=driver.findElement(By.xpath("//a[@class='nav-a nav-a-2   nav-progressive-attribute']"));
		hellosignin.click();
		
		WebElement email=driver.findElement(By.xpath("//input[@id='ap_email_login']"));
		email.sendKeys("revathysheejaradhakrishnan@gmail.com");
		
		WebElement continuebtn=driver.findElement(By.xpath("//span[@id='continue']"));
		continuebtn.click();
		
		
	}
	
	
	
	
	

}
