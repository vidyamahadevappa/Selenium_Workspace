package webdriver_programs;

import org.apache.batik.anim.values.AnimatableIntegerValue;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for quit() */
public class p10 {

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
		driver.findElement(
			    AntiGravity.byAI("followall")
			).click();
		/* pauses the execution for 4 sec */
		Thread.sleep(4000);
		/* will close all the windows */
		driver.quit();
		driver.findElement(By.id("followall")).click();
	}
}
