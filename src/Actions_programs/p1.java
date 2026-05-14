package Actions_programs;

import java.awt.AWTException;
import java.awt.Robot;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
/* program for mouseover operation */
public class p1 {

	public static void main(String[] args) throws AWTException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.google.com");
        /* identifies the resources */
		WebElement resources = driver.findElement(By.
				   xpath("//a[contains(text(),'Resources')]"));
		/* creates an Object of Actions class */
		Actions a=new Actions(driver);
		/* Mouse overs on the specified element */
		a.moveToElement(resources).perform();
		
//		int x = resources.getLocation().getX();
//		int y = resources.getLocation().getY();
//		
//		Robot r=new Robot();
//		
//		r.mouseMove(x, y);
	}
}
