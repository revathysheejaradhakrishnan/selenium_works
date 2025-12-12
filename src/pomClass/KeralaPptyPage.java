package pomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KeralaPptyPage 
{
 WebDriver driver;
 
 
 @FindBy(id="ulogin")WebElement username;
 @FindBy(id="upass")WebElement password;
 @FindBy(id="sub_logbtn")WebElement button;
 
 
 public KeralaPptyPage(WebDriver driver)
 {
	 this.driver=driver; // to get browser details
	 PageFactory.initElements(driver,this); // to initialize/locate webelements
 }
 
 public void setvalues(String Username,String Password)
 {
	 username.sendKeys(Username);
	 password.sendKeys(Password);
 }
 public void login()
 {
	 button.click();
 }
}
