package junit_package;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;


import org.junit.Test;

public class Linkvalidation {
	String urltext="https://www.google.com/";
	
	@Test
	public void linktesting() throws Exception 
	{
		URI obj=new URI(urltext); // to check the text is in link format
		URL link=obj.toURL(); //convert URI to URL
		HttpURLConnection conn=(HttpURLConnection)link.openConnection();  // to send request and get response
		
		//HttpURLConnection conn=(HttpURLConnection)obj.toURL().openConnection();
		
		int respcode=conn.getResponseCode(); // to get the response code.
		
		System.out.println("The response code is: "+respcode);
		
	}

}
