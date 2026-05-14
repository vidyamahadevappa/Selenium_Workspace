package testng_programs;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class p17 {
	@Test
	public void actiLoginScript() throws Throwable
	{
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();		
		
		SoftAssert s=new SoftAssert();
		
		Set<String> handles = driver.getWindowHandles();
		/* validates whether the browser is open*/
		s.assertEquals(handles.size(),8);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		driver.manage().window().maximize();
		driver.get("https://demo.actitime.com/login.do");
		
		String expectedLoginPageTitle="actiTIME ";
		String actualLoginPageTitle = driver.getTitle();
		/* validate whether the login has happened*/
		s.assertEquals(actualLoginPageTitle, expectedLoginPageTitle);
		
		driver.findElement(By.name("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.id("loginButton")).click();
		
		Thread.sleep(3000);
		
		String expectedLandingPageTitle="actiTIME - Enter Time";
		String actualLandingPageTitle = driver.getTitle();
		/*validates whether the login has happened*/
		s.assertEquals(actualLandingPageTitle, expectedLandingPageTitle);
		
		s.assertAll();
	}
}
