package testng_programs;

import org.testng.annotations.Test;

public class p22 {

	@Test(groups= {"functional","smoke"})
	public void Script1()
	{
		System.out.println("from script-1");
	}
	@Test(groups= {"functional"})
	public void Script2()
	{
		System.out.println("from script-2");
	}
	@Test(groups= {"integration"})
	public void Script3()
	{
		System.out.println("from script-3");
	}
	@Test(groups= {"integration"})
	public void Script4()
	{
		System.out.println("from script-4");
	}
	@Test(groups= {"smoke"})
	public void Script5()
	{
		System.out.println("from script-5");
	}
}
