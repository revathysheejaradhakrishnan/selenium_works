package junit_package;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testlogin
{
          ChromeDriver driver;
          
          
           @Before
          public void setup()
          {
        	  driver=new ChromeDriver();
        	  driver.get("https://practicetestautomation.com/practice-test-login/");
        	  driver.manage().window().maximize();
          }
          
          
          @Test
          public void login()
          {
        	  WebElement name= driver.findElement(By.id("username"));
        	  name.sendKeys("student");
        	  
        	  WebElement pass=driver.findElement(By.id("password"));
        	  pass.sendKeys("Password123");
        	  
        	  WebElement lgnbutton=driver.findElement(By.id("submit"));
        	  lgnbutton.click();
        	  
          }
          @After
          public void teardown()
          {
        	  driver.quit();
          }
          
}
