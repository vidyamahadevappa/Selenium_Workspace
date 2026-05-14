package testng_programs;

import org.testng.Assert;
import org.testng.annotations.Test;

public class p21 {
	@Test(dependsOnMethods= {"loginscript","userScript"})
	public void addUserScript()
	{
		System.out.println("addUser script");
	}

	@Test
	public void loginscript()
	{
		System.out.println("login script");
	}
	
	@Test(dependsOnMethods= {"loginscript"})
	public void userScript()
	{
		System.out.println("users script");
		Assert.fail();
	}
	
}
