package testng_programs;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class p11 {
	
	@DataProvider
	public Object[] demoData()
	{
		Object[] data= {"samantha",'$',100,true,25.5f};
		
		return data;
	}

	@Test(dataProvider="demoData")
	public void script(Object x)
	{
		System.out.println(x);
	}
}
