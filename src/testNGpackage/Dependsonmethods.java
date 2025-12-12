package testNGpackage;

import org.testng.annotations.Test;

public class Dependsonmethods 
{
	
	//@Test(enabled=false)   //error
	//public void reg()
	//{
	//	System.out.println("registration method");
	//}
	
	@Test()
	public void reg()
	{
		System.out.println("registration method");
	}
	
	@Test(dependsOnMethods="reg")
	public void log()
	{
		System.out.println("login method");
	}
	
	@Test(dependsOnMethods={"reg","log"})
	public void home()
	{
		System.out.println("home method");
	}

}
