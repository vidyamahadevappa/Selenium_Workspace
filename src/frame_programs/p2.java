package frame_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p2 {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/page2.html");
		/* identifies textbox t2 and enters the data */
		driver.findElement(By.id("t2")).sendKeys("selenium");		
	
		/* switches the control to the specified frame */
		//driver.switchTo().frame("f1");
		driver.switchTo().frame("n1");
		
		/* identifies textbox t1 and enters the data */
		driver.findElement(By.id("t1")).sendKeys("java");
		
		/* pauses the program for 3 sec*/
		Thread.sleep(3000);
		
		/* identifies textbox t1 and clears the data */
		driver.findElement(By.id("t1")).clear();
		
		/* switches the control to the immediate parent frame */
		driver.switchTo().parentFrame();	
		
		/* identifies textbox t2 and clears the data */
		driver.findElement(By.id("t2")).clear();
	}
}
