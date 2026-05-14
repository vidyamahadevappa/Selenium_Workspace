package testng_programs;

import org.testng.annotations.Test;

public class p20 {
	@Test(priority=3)
	public void addUsercript()
	{
		System.out.println("addUser script");
	}

	@Test(invocationCount=6,priority=1)
	public void loginscript()
	{
		System.out.println("login script");
	}
	
	@Test(priority=2)
	public void userScript()
	{
		System.out.println("users script");
	}
	
}
