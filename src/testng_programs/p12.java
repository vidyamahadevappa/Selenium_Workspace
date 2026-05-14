package testng_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class p12 {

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
	@Test(dataProvider="actiLoginData")
	public void actiLoginScript(String un,String pw)
	{
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		driver.manage().window().maximize();
		driver.get("https://demo.actitime.com/login.do");
		driver.findElement(By.name("username")).sendKeys(un);
		driver.findElement(By.name("pwd")).sendKeys(pw);
		driver.findElement(By.id("loginButton")).click();
		driver.quit();
		
	}
}
