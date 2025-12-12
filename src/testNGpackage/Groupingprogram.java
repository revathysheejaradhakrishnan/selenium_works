package testNGpackage;

import org.testng.annotations.Test;

public class Groupingprogram {
	
	@Test(priority=3,groups="sanity")
	public void test1()
	{
		System.out.println("Test1 Method");
	}
	
	@Test(priority=1,groups="sanity")
	public void test2()
	{
		System.out.println("Test2 Method");
	}
	
	@Test(priority=2,groups="smoke")
	public void test3()
	{
		System.out.println("Test3 Method");
	}

}
