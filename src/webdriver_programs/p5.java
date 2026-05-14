package webdriver_programs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for getWindowHandle() and getWindowHandles()*/

public class p5 {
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
		/* returns the reference of main window */
		String mainWindow = driver.getWindowHandle();
		System.out.println(mainWindow);
		/* returns the reference of all windows */
		Set<String> allWindows = driver.getWindowHandles();
		System.out.println(allWindows);
		/* returns the type of set */
		System.out.println(allWindows.getClass().getName());
		
		System.out.println("------------------------------");
		
		for(String lv:allWindows)
		{
			System.out.println(lv);
		}
			
	}
}
