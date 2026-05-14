package testng_programs;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class p15 {
	@Test
	public void actiLoginScript() throws Throwable
	{
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		WebDriver driver = new ChromeDriver();	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		driver.manage().window().maximize();
		driver.get("https://demo.actitime.com/login.do");
		WebElement cb = driver.findElement(By.id("keepLoggedInCheckBox"));
		
		/* validates whether the checkbox is selected*/
	//	Assert.assertEquals(cb.isSelected(), true);
		
		Assert.assertTrue(cb.isSelected());
	}
}
