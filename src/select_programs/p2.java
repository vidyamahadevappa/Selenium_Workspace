package select_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/* program for deselect operation*/
public class p2 {

	public static void main(String[] args) throws InterruptedException  {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/select.html");
		/* identifies the list box */
		WebElement listBox = driver.findElement(By.id("KB"));
		/* creates an Object of Select class */
		Select s=new Select(listBox);
		/* selects the option by based on index */
		s.selectByIndex(1);
		/* selects the option by based on value attribute */
		s.selectByValue("B");
		/* selects the option by based on text */
		s.selectByVisibleText("PepperChicken");
		
		/* pauses for 3 sec */
		Thread.sleep(3000);
		
		/* deselects the option by based on index */
//		s.deselectByIndex(1);
		/* deselects the option by based on value attribute */
//		s.deselectByValue("B");
		/* deselects the option by based on text */		
//		s.deselectByVisibleText("PepperChicken");
		
		/*deselects all the options */
		s.deselectAll();
	}
}
