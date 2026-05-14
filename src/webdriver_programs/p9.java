package webdriver_programs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program to handle multiple tabs */
public class p9 {
	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies and clicks on actitimeInc */
		driver.findElement(By.linkText("actiTIME Inc.")).click();
		/* pauses for 3 sec*/
		Thread.sleep(3000);
        
		multipleTabs(driver);
	}
	
	public static void multipleTabs(WebDriver driver)
	{
		 /* returns the reference of main tab */
		String mainTab = driver.getWindowHandle();
		 /* returns the reference of all tabs */
		Set<String> allTabs = driver.getWindowHandles();
		
		for(String lv:allTabs)
		{
			/* switches the control to the specified tab*/
			driver.switchTo().window(lv);
			/* closes  the main tab */
			if(lv.equals(mainTab))
			{
				driver.close();
			}
		}
		
	}
}
