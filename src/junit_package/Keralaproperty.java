package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Keralaproperty 
{
       ChromeDriver driver;
       
       @Before
       public
       void setup()
       {
    	   driver=new ChromeDriver();
    	   driver.get("https://keralaproperty.in/member/login/");
    	   driver.manage().window().maximize();
       }
       
       
       @Test
       public void keralapptylogin()
       {
    	   WebElement username= driver.findElement(By.id("ulogin"));
    	   username.sendKeys("gdgdhjd");
    	   
    	   WebElement password=driver.findElement(By.id("upass"));
    	   password.sendKeys("df45");
    	   
    	   WebElement loginbutton=driver.findElement(By.id("ulogin"));
    	   loginbutton.click();
       }
       
       @After
       public void teardown()
       {
    	  driver.quit(); 
       }
       
       
       
       
       
       
       
       
       
       
       
       
}
