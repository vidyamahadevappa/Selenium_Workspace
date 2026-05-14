package testng_programs;

import org.testng.annotations.DataProvider;

import apache_programs.p4;

public class ActitimeDataprovider {

	@DataProvider
	public Object[] demoData()
	{
		Object[] data= {"samantha",'$',100,true,25.5f};
		
		return data;
	}
	@DataProvider(parallel=true)
	public Object[][] actiLoginData() {
		Object[][] d = new Object[3][2];
		d[0][0]="admin";
		d[0][1]="manager";
		d[1][0]="shreyas";
		d[1][1]="youtuber";
		d[2][0]="sarvesh";
		d[2][1]="sundra";
		return d;
	}
	
	@DataProvider
	public Object[][] addUserData() throws Throwable
	{
		Object[][] d = new Object[1][5];
		d[0][0]=p4.getData("adduser", 1, 0);
		d[0][1]=p4.getData("adduser", 1, 1);
		d[0][2]=p4.getData("adduser", 1, 2);
		d[0][3]=p4.getData("adduser", 1, 3);
		d[0][4]=p4.getData("adduser", 1, 4);
		return d;
	}
}
