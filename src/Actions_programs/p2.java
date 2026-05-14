package Actions_programs;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

/* program for drag and drop */
public class p2 {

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
		driver.get("http://www.dhtmlgoodies.com/submitted-scripts/i-google-like-drag-drop/index.html");
	    /* identifies block1 */
		WebElement block1 = driver.findElement(By.xpath("//h1[text()='Block 1']"));
		/* identifies block4 */
		WebElement block4 = driver.findElement(By.xpath("//h1[text()='Block 4']"));
		/* creates an Object of Actions class */
		Actions a=new Actions(driver);
		/* drags block1 and releases over block4 */
		a.dragAndDrop(block1, block4).perform();
	}
}
