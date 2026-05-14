package Actions_programs;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/* program for right click*/

public class p3 {

	public static void main(String[] args) throws AWTException, InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies actiTIME Inc */
		WebElement link = driver.findElement(By.xpath("//a[text()='actiTIME Inc.']"));
        /* creates an Object of Actions class */
		Actions a=new Actions(driver);
		/* right clicks on actiTIME Inc */
		a.contextClick(link).perform();
		
		/* creates an Object of Robot class */
		Robot r=new Robot();		
		/* opens link in incognito */
		r.keyPress(KeyEvent.VK_G);
		r.keyRelease(KeyEvent.VK_G);
	}
}
