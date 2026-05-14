package testng_programs;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class p9 {

	@Parameters("shreyas")
	@Test
	public void demoScript(String data)
	{
		System.out.println("from demo script the data is"+data);
		
	}
}
