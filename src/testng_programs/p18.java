package testng_programs;

import org.testng.annotations.Test;

public class p18 {
	@Test(priority=10)
	public void addUsercript()
	{
		System.out.println("addUser script");
	}

	@Test(priority=1)
	public void loginscript()
	{
		System.out.println("login script");
	}
	
	@Test(priority=5)
	public void userScript()
	{
		System.out.println("users script");
	}
	
	
}
