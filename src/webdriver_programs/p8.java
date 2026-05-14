package webdriver_programs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program to close all the child windows and retain main window */
public class p8 {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.lambdatest.com/selenium-playground/window-popup-modal-demo");
		/* identifies and clicks on followall button */
		driver.findElement(By.id("followall")).click();
		/* pauses the execution for 4 sec */
		Thread.sleep(4000);
		
       // multipleWindows(driver);
        /* retrieves the title of main window */
        System.out.println(driver.getTitle());
	}
	
	public static void multipleWindows(WebDriver driver)
	{   /* returns the reference of main window */
		String mainWindow = driver.getWindowHandle();
		/* returns the reference of all windows */
		Set<String> allWindows = driver.getWindowHandles();
		
		for (String lv : allWindows) {
			/* switches the control to the specified window */
			driver.switchTo().window(lv);
			/* closes all the child windows */
			if(!lv.equals(mainWindow))
			{
				driver.close();
			}
		}
		/* switches the control to the main window */
		driver.switchTo().window(mainWindow);
		
	}
	
	
}
