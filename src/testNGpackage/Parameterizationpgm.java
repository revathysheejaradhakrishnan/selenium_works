package testNGpackage;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizationpgm {

	@Parameters("s")
	
	@Test
	public void test1(String s)
	{
		System.out.println("Test1 Method");
		System.out.println(s);
	}
}
