package webdriver_programs;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program to close facebook window */
public class p7 {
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

		/* returns the reference of all windows */
		Set<String> allWindows = driver.getWindowHandles();

		for (String lv : allWindows) {
			/* switches the control to the specified window */
			driver.switchTo().window(lv);
			/* retrieves the title of the window*/
			String title = driver.getTitle();
			/* closes the window which contains Facebook in the title*/
			if(title.contains("Facebook"))
			{
				driver.close();
			}
			
			/* pauses for 1 sec */
			Thread.sleep(1000);
		}

	}
}
